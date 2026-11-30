# 景区门票预约与导览系统

游客在线预约景区门票、浏览导览路线，入园时由工作人员核销电子凭证，后台可查看预约与核销状态。

## 技术栈

- JavaEE8：`javax.servlet.*`、JSP 2.3、JSTL 1.2、Servlet 4.0
- Tomcat9 / JDK11 / Maven 3.8+ / MySQL8
- JDBC + PreparedStatement + DAO 分层
- Docker 容器部署（Tomcat9 镜像 + MySQL8 容器）

> 本项目不使用 `jakarta.*`、不使用 Tomcat10+、不使用 SpringBoot。

## 核心功能

- 门票列表与库存展示（Ticket）
- 预约新增与状态查询（Reservation）
- 导览路线查看（Guide）
- 凭证核销与重复核销拦截（Checkin）
- Session 登录鉴权、UTF-8 编码过滤器、健康检查端点

## 业务规则

1. 预约日期不能早于当前日期；
2. 同一凭证核销后不可重复核销；
3. 门票库存为 0 时不允许新增预约。

## 本地开发启动

```bash
# 1. 初始化数据库
mysql -u root -p < sql/init.sql
# 2. 构建
mvn clean package -DskipTests
# 3. 将 target/scenic-ticket.war 复制到 Tomcat9/webapps，启动 Tomcat
# 4. 访问
http://localhost:8080/scenic/login.jsp
```

演示账号：`staff / 123456`

## 部署

完整从零部署步骤见 [DEPLOY.md](DEPLOY.md)。

## 配对部署验证

本项目已由搭档 ascend-99 在其 Docker 20.10 环境中依据 DEPLOY.md 独立部署成功，
访问 `http://<搭档环境IP>:8080/scenic/login.jsp` 完成登录、预约与核销演示。
证据见搭档仓库 issue #3 与截图。（请将 IP 与 issue 链接替换为实际值）

## AI 生成记录

选题、AI 对话、人工修改与冲突记录见 [docs/AI_IDEA.md](docs/AI_IDEA.md)。
