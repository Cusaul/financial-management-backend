package com.kira.developdatamodel.service;

import com.kira.developdatamodel.entity.Client;
import com.kira.developdatamodel.entity.FinancialAdvisor;
import com.kira.developdatamodel.repository.ClientRepository;
import com.kira.developdatamodel.repository.FinancialAdvisorRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final FinancialAdvisorRepository financialAdvisorRepository;
    private final ClientRepository clientRepository;

    public CustomUserDetailsService(FinancialAdvisorRepository financialAdvisorRepository,
                                    ClientRepository clientRepository) {
        this.financialAdvisorRepository = financialAdvisorRepository;
        this.clientRepository = clientRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 先尝试通过邮箱查找财务顾问
        FinancialAdvisor advisor = financialAdvisorRepository.findByEmail(username).orElse(null);
        if (advisor != null) {
            return new User(
                    String.valueOf(advisor.getId()),
                    advisor.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADVISOR"))
            );
        }

        // 再尝试通过手机号查找财务顾问
        advisor = financialAdvisorRepository.findByPhone(username).orElse(null);
        if (advisor != null) {
            return new User(
                    String.valueOf(advisor.getId()),
                    advisor.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADVISOR"))
            );
        }

        // 尝试通过邮箱查找客户
        Client client = clientRepository.findByEmail(username).orElse(null);
        if (client != null) {
            return new User(
                    String.valueOf(client.getId()),
                    client.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_CLIENT"))
            );
        }

        // 尝试通过手机号查找客户
        client = clientRepository.findByPhone(username).orElse(null);
        if (client != null) {
            return new User(
                    String.valueOf(client.getId()),
                    client.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_CLIENT"))
            );
        }

        // 所有方式都未找到用户
        throw new UsernameNotFoundException("用户不存在：" + username);
    }
}
