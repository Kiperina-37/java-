# 校园食堂外卖点餐推荐系统

原生 Java 17 + Swing + MySQL/JDBC 实现，零第三方 GUI 依赖，自研组件封装与布局管理器。仓库内含可直接运行的 `demo1.jar`（已打包 MySQL 驱动）与完整数据库初始化脚本 `init.sql`。

## 一键运行

1. 安装 JDK 17 及以上、MySQL 8.0
2. 导入数据库（在 MySQL 命令行执行）：

   ```bash
   mysql -uroot -p < init.sql
   ```

3. 双击 `run.bat`（或执行 `java -jar demo1.jar`）

若本机 MySQL root 密码不是 `12345678`，修改 `src/main/java/Dbutil.java` 中的密码后，重新编译打包即可；也可以直接用 IDEA 打开本项目运行 `Main`。

## 测试账号

| 角色 | 账号 | 密码 |
|---|---|---|
| 管理员 | admin | 1234567 |
| 会员 | user01 | 1234567 |
| 会员 | user02 ~ user20 | 123456 |

## 数据库结构

- `users`：账号与角色（`id` 为主键）
- `dishes`：菜品信息（菜名、类别、价格、口味、窗口、销量、简介）
- `preferences`：会员饮食偏好（`user_id` 外键关联 `users.id`，一个用户一条）

推荐功能按 `preferences.want_*` 与 `dishes` 的类别、价格、口味、窗口逐项匹配打分并生成推荐理由。

## 项目结构

- `src/main/java/`：38 个 Java 类，默认包
- `pictures/`：登录背景与暖心驿站图片（运行时按相对路径读取，请勿删除）
- `pom.xml`：Maven 配置，依赖 `mysql-connector-j 8.4.0`
- `init.sql`：建库建表 + 初始数据（21 用户 / 20 菜品 / 20 偏好）
- `check.sql`：常用数据库查看与三表连通核对命令
- `demo1.jar`：含依赖的可执行 jar
- `run.bat`：Windows 一键启动脚本
