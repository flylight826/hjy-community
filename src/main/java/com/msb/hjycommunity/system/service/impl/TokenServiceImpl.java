package com.msb.hjycommunity.system.service.impl;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.msb.hjycommunity.common.constant.Constants;
import com.msb.hjycommunity.common.utils.RedisCache;
import com.msb.hjycommunity.common.utils.UUIDUtils;
import com.msb.hjycommunity.system.domain.LoginUser;
import com.msb.hjycommunity.system.service.TokenService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/19 - 04 - 19 - 下午5:27
 * @Description com.msb.hjycommunity.system.service.impl
 */
@Service
public class TokenServiceImpl implements TokenService {
    // 令牌自定义标识
    @Value("${token.header}")
    private String header;

    // 令牌秘钥
    @Value("${token.secret}")
    private String secret;

    // 令牌有效期（默认30分钟）
    @Value("${token.expireTime}")
    private int expireTime;

    @Autowired
    private RedisCache redisCache;

    //毫秒
    private static final long MILLIS_SECOND = 1000;

    //分钟
    private static final long MILLIS_MINUTE = 60 * MILLIS_SECOND;

    //20分钟
    private static final long MILLIS_MINUTE_TEN = 20 * MILLIS_MINUTE;

    /**
     * 创建令牌
     *
     * @param loginUser
     * @return
     */
    @Override
    public String createToken(LoginUser loginUser) {
        //设置唯一用户标识
        String userKey = UUIDUtils.randomUUID();
        loginUser.setToken(userKey);

        // 刷新令牌保存用户信息
        refreshToken(loginUser);

        Map<String, Object> claims = new HashMap<String, Object>();
        claims.put(Constants.LOGIN_USER_KEY, userKey);

        //创建token, 将用户唯一标识 通过setClaims方法 保存到token中
        String token = Jwts.builder().setClaims(claims).signWith(SignatureAlgorithm.HS256, secret).compact();

        return token;
    }

    @Override
    public void refreshToken(LoginUser loginUser) {
        loginUser.setLoginTime(System.currentTimeMillis());
        //过期时间30分钟
        loginUser.setExpireTime(loginUser.getLoginTime() + expireTime * MILLIS_MINUTE);
        // 根据uuid将loginUser缓存
        String userKey = getTokenKey(loginUser.getToken());
        redisCache.setCacheObject(userKey,loginUser,expireTime,TimeUnit.MINUTES);
    }

    @Override
    public LoginUser getLoginUser(HttpServletRequest request) {
        //获取请求携带的token
        String token = getToken(request);
        if (StringUtils.isNotBlank(token)) {
            Claims claims = parseToken(token);
            //解析对应的用户信息和权限信息
            String uuid = (String)claims.get(Constants.LOGIN_USER_KEY);
            String userKey = getTokenKey(uuid);
            LoginUser loginUser = redisCache.getCacheObject(userKey);
            return loginUser;
        }
        return null;
    }

    @Override
    public void verifyToken(LoginUser loginUser) {
        long expireTime = loginUser.getExpireTime();
        long currentTimeMillis = System.currentTimeMillis();
        if (expireTime - currentTimeMillis <= MILLIS_MINUTE_TEN) {
            refreshToken(loginUser);
        }
    }

    @Override
    public void setLoginUser(LoginUser loginUser) {
        if (!Objects.isNull(loginUser) && StringUtils.isNotBlank(loginUser.getToken())) {
            refreshToken(loginUser);
        }
    }

    @Override
    public void delLoginUser(String token) {
        if (StringUtils.isNotBlank(token)) {
            String tokenKey = getTokenKey(token);
            redisCache.deleteObject(tokenKey);
        }
    }

    private Claims parseToken(String token) {
        return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody();
    }

    private String getTokenKey(String uuid) {
        String userKey = Constants.LOGIN_TOKEN_KEY + uuid;
        return userKey;
    }

    private String getToken(HttpServletRequest request){
        String token = request.getHeader(this.header);
        if(!StringUtils.isBlank(token) && token.startsWith(Constants.TOKEN_PREFIX)){
            token = token.replace(Constants.TOKEN_PREFIX, "");
        }
        return token;
    }
}
