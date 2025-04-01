package com.renne.ai.dbcmcp.utils;

import com.alibaba.druid.pool.DruidDataSource;
import com.renne.ai.dbcmcp.constant.Constants;
import com.renne.ai.dbcmcp.domain.SysDataSource;

public class DataSourceComposeUtils
{

    /** MySQL连接字符串模板 */
    private static final String URL_TEMPLATE_MYSQL = "jdbc:mysql://{}:{}/{}?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=true&serverTimezone=GMT%2B8";
    /** SQL Server连接字符串模板 */
    private static final String URL_TEMPLATE_SQLSERVER = "jdbc:sqlserver://{}:{};SelectMethod=cursor;DatabaseName={}";
    /** PostgreSQL连接字符串模板 */
    private static final String URL_TEMPLATE_POSTGRESQL = "jdbc:postgresql://{}:{}/{}?currentSchema={}&ssl=false";

    public static DruidDataSource composeDruidDataSource(SysDataSource dataSource)
    {
        DruidDataSource druidDataSource = new DruidDataSource();
        druidDataSource.setUsername(dataSource.getUsername());
        if (StringUtils.isNotEmpty(dataSource.getPassword()))
        {
            druidDataSource.setPassword(dataSource.getPassword());
        }
        // 判断数据库类型，可以继续 if else 判断是否是其他数据库
        if (StringUtils.equals(dataSource.getDbType(), Constants.DATABASE_TYPE_MYSQL))
        {
            druidDataSource.setUrl(StringUtils.format(URL_TEMPLATE_MYSQL, dataSource.getHost(), dataSource.getPort(),
                    dataSource.getName()));
        }
        else if (StringUtils.equals(dataSource.getDbType(), Constants.DATABASE_TYPE_SQLSERVER))
        {
            druidDataSource.setUrl(StringUtils.format(URL_TEMPLATE_SQLSERVER, dataSource.getHost(),
                    dataSource.getPort(), dataSource.getName()));
        }
        else if (StringUtils.equals(dataSource.getDbType(), Constants.DATABASE_TYPE_POSTGRESQL))
        {
            druidDataSource.setUrl(StringUtils.format(URL_TEMPLATE_POSTGRESQL, dataSource.getHost(),
                    dataSource.getPort(), dataSource.getName(), dataSource.getSchemaName()));
        }
        else
        {
            throw new RuntimeException("数据库驱动类型无效");
        }
        return druidDataSource;
    }
}
