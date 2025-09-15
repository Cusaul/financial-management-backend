package com.kira.developdatamodel.config;

import com.kira.developdatamodel.entity.FinancialAdvisor;
import com.kira.developdatamodel.entity.Portfolio;
import com.kira.developdatamodel.repository.ClientRepository;
import com.kira.developdatamodel.repository.FinancialAdvisorRepository;
import com.kira.developdatamodel.repository.PortfolioRepository;
import com.kira.developdatamodel.repository.SecurityRepository;
import com.kira.developdatamodel.entity.Client;
import com.kira.developdatamodel.entity.Security;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;

@Component
public class DatabaseInitializer {

    private final FinancialAdvisorRepository advisorRepository;
    private final ClientRepository clientRepository;
    private final SecurityRepository securityRepository;
    private final PortfolioRepository portfolioRepository;

    @Autowired
    public DatabaseInitializer(FinancialAdvisorRepository advisorRepository,
                               ClientRepository clientRepository,
                               SecurityRepository securityRepository,
                               PortfolioRepository portfolioRepository) {
        this.advisorRepository = advisorRepository;
        this.clientRepository = clientRepository;
        this.securityRepository = securityRepository;
        this.portfolioRepository = portfolioRepository;
    }

    @PostConstruct
    @Transactional
    public void initialize() {
        try {
            System.out.println("开始初始化数据库数据...");

            // 检查是否已经有数据
            if (advisorRepository.count() > 0 &&
                    clientRepository.count() > 0 &&
                    securityRepository.count() > 0) {
                System.out.println("数据库中已有数据，跳过初始化");
                return;
            }

            // 创建财务顾问
            if (advisorRepository.count() == 0) {
                FinancialAdvisor advisor = new FinancialAdvisor();
                advisor.setName("张财务顾问");
                advisor.setEmail("advisor@example.com");
                advisor.setPassword("$2a$10$GQxJ854eL5Q6WvX5QZJ6eO7lZ9Y8mN7o8pQ9rS0tU1vV2wX3yZ4"); // 密码: 123456
                advisor.setPhone("13800138000");
                advisor.setDepartment("财富管理部");
                advisorRepository.save(advisor);

                System.out.println("财务顾问数据已生成");
            }

            // 创建证券
            if (securityRepository.count() == 0) {
                Security[] securities = {
                        new Security("贵州茅台", "600519", 1, "白酒龙头企业"),
                        new Security("中国平安", "601318", 1, "保险金融集团"),
                        new Security("十年国债", "019547", 2, "国债产品"),
                        new Security("沪深300ETF", "510300", 3, "指数基金"),
                        new Security("黄金期货", "AU2006", 4, "黄金期货合约"),
                        new Security("沪深300期权", "IO2006", 5, "指数期权合约")
                };

                Arrays.stream(securities).forEach(securityRepository::save);
                System.out.println("证券数据已生成");
            }

            // 创建客户和投资组合
            if (clientRepository.count() == 0) {
                FinancialAdvisor advisor = advisorRepository.findByEmail("advisor@example.com").orElse(null);
                if (advisor != null) {
                    // 创建客户
                    Client client = new Client();
                    client.setName("李客户");
                    client.setEmail("client@example.com");
                    client.setPassword("$2a$10$GQxJ854eL5Q6WvX5QZJ6eO7lZ9Y8mN7o8pQ9rS0tU1vV2wX3yZ4"); // 密码: 123456
                    client.setPhone("13900139000");
                    client.setAddress("北京市朝阳区");
                    client.setFinancialAdvisor(advisor);
                    clientRepository.save(client);

                    // 创建投资组合
                    Portfolio portfolio = new Portfolio();
                    portfolio.setName("李客户的投资组合");
                    portfolio.setClient(client);
                    portfolio.setCreationDate(LocalDate.now());
                    portfolio.setRiskLevel(3); // 中等风险
                    portfolioRepository.save(portfolio);

                    System.out.println("客户和投资组合数据已生成");
                }
            }

            System.out.println("数据库数据初始化完成！");

        } catch (Exception e) {
            System.err.println("数据初始化失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
