
package it.cybsec.gestoreHotel.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.*;
import java.util.stream.Collectors;

public class KeycloakRealmRoleConverter implements Converter<Jwt, Collection<GrantedAuthority>> {

    @Override
    public Collection<GrantedAuthority> convert(Jwt jwt) {
        // prendo i ruoli dal claim realm_access → roles
        var realmRoles = Optional.ofNullable(jwt.getClaimAsMap("realm_access"))
                .map(m -> (Collection<String>) m.get("roles"))
                .orElseGet(List::of);

        // li trasformo in GrantedAuthority compatibili con Spring Security
        return realmRoles.stream()
                .map(r -> new SimpleGrantedAuthority("ROLE_" + r.toUpperCase()))
                .collect(Collectors.toSet());
    }
}


