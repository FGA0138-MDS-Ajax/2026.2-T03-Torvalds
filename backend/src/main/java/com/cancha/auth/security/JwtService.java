package com.cancha.auth.security;

import com.cancha.auth.model.Papel;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JOSEObjectType;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;

/** Emite tokens assinados que identificam a conta pelo subject e o perfil pela claim "papel". */
@Service
public class JwtService {

    /** Claim com o perfil de acesso da conta (ALUNO, REPRESENTANTE_ESCOLAR ou ADMINISTRADOR_SISTEMA). */
    public static final String CLAIM_PAPEL = "papel";
    private final SecretKey secretKey;
    private final JwtProperties properties;

    public JwtService(SecretKey secretKey, JwtProperties properties) {
        this.secretKey = secretKey;
        this.properties = properties;
    }

    /** Emite o token de uma conta de aluno. */
    public String emitir(Long alunoId){
        return emitir(alunoId, Papel.ALUNO);
    }

    /** Emite o token da conta, com o perfil de acesso na claim {@value #CLAIM_PAPEL}. */
    public String emitir(Long usuarioId, Papel papel){
        if(usuarioId == null || usuarioId <=0){
            throw new IllegalArgumentException("O ID do usuário deve ser positivo.");
        }
        if(papel == null){
            throw new IllegalArgumentException("O perfil do usuário é obrigatório.");
        }

        Instant agora = Instant.now();

        JWTClaimsSet claims =
                new JWTClaimsSet.Builder()
                        .subject(usuarioId.toString())
                        .claim(CLAIM_PAPEL, papel.name())
                        .issueTime(Date.from(agora))
                        .expirationTime(Date.from(agora.plus(properties.expiration())))
                        .build();

        SignedJWT jwt =
                new SignedJWT(
                        new JWSHeader.Builder(JWSAlgorithm.HS256)
                                .type(JOSEObjectType.JWT)
                                .build(),
                        claims
                );

        try{
            jwt.sign(new MACSigner(secretKey.getEncoded()));
            return jwt.serialize();
        } catch(JOSEException exception){
            throw new IllegalStateException("Não foi possível emitir o token JWT.", exception);
        }
    }
}
