package com.student.until;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
public class SqlSessionFactoryUtils {

    // 定义工厂
    private static SqlSessionFactory sqlSessionFactory;
    // 静态代码块
    static {
        try {
            // 读取配置文件
            String resource = "mybatis-config.xml";
            InputStream inputStream = Resources.getResourceAsStream(resource);
            // 创建工厂
            sqlSessionFactory = new SqlSessionFactoryBuilder()
                            .build(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    // 获取工厂
    public static SqlSessionFactory
    getSqlSessionFactory() {return sqlSessionFactory;}
}
