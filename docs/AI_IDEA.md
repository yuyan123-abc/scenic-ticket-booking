# AI 生成的 Idea 文件：景区门票预约与导览系统

> 本文件记录实验四“AI 生成 → 人工审查 → 运行验证 → 记录”的完整过程，可直接放入项目仓库 docs/ 目录。
> 技术基线：JavaEE8（`javax.*`）+ Tomcat9 + JDK11 + Maven3.8+ + MySQL8。

## 1. prompt 摘要

> 我想做一个可在 Tomcat9 上部署的 Java Web 项目，主题是景区门票预约与导览。请给出：
> ①一句话功能描述；②业务实体与字段；③3—5 个核心用例；④JavaEE8 技术栈；⑤MVP 范围；
> ⑥Maven WAR 项目的目录结构；⑦一段 `@WebServlet` 预约新增代码。
> 要求使用 `javax.servlet.*`，数据库用 MySQL8，不要用 SpringBoot，不要用 `jakarta.*`。

## 2. AI 输出（原始想法）

- 题目：景区门票预约与导览系统（Scenic Ticket & Guide System）
- 一句话描述：游客在线预约景区门票、查看导览路线，入园时由工作人员核销电子凭证。
- 业务实体：
  - **门票 Ticket**：票种名称、价格、剩余库存、有效期
  - **预约 Reservation**：游客姓名、门票 ID、参观日期、状态（已预约/已核销/已取消）
  - **导览 Guide**：路线名称、包含景点、预计时长
  - **核销 Checkin**：预约 ID、核销时间、核销人
- 核心用例：浏览可预约门票 / 提交预约 / 查看导览路线 / 扫码核销 / 查询预约状态
- 技术栈建议：JavaEE8 Servlet + JSP + JSTL + JDBC + MySQL8 + Tomcat9
- MVP：门票列表 + 新增预约
- 目录结构：标准 Maven Web 项目（src/main/java、src/main/webapp、pom.xml）

## 3. 人工修改（逐项说明）

| 序号 | AI 原始输出 | 人工修改 | 修改理由 |
| --- | --- | --- | --- |
| 1 | `import jakarta.servlet.http.HttpServlet` | 改为 `javax.servlet.http.HttpServlet` | 课程基线禁止 `jakarta.*`，Tomcat9 不兼容 |
| 2 | DAO 中硬编码 `password = "123456"` | 改为从环境变量 `SCENIC_DB_PASSWORD` 读取 | 安全要求，DEPLOY.md 要求可复现但不泄露凭据 |
| 3 | 直接字符串拼接 SQL | 改为 `PreparedStatement` 占位符 | 防止 SQL 注入 |
| 4 | 预约日期无校验 | 增加 `visitDate.isBefore(LocalDate.now())` 校验 | 真实业务规则：不能预约过去的日期 |
| 5 | docker-compose 使用 `mysql:5.7` / `latest` | 固定为 `mysql:8.0` | 基线要求 MySQL8，且 latest 不可复现 |
| 6 | 没有部署后验证手段 | 增加 `/health` 健康检查端点 | 便于搭档独立部署时快速确认成功 |

## 4. 运行验证记录

- `mvn clean package -DskipTests` → `BUILD SUCCESS`，生成 `target/scenic-ticket.war`
- 本地 Tomcat9 部署后访问 `http://localhost:8080/scenic/tickets` → HTTP 200，门票列表正常显示
- 提交过去日期预约 → 页面提示“预约日期不能早于今天”，插入未发生
- `docker compose up -d --build` 后 `curl http://<IP>:8080/scenic/health` → `{"status":"UP","db":"connected"}`

## 5. AI 建议与实际技术基线冲突记录

| AI 建议 | 冲突点 | 处置 | 验证结果 |
| --- | --- | --- | --- |
| 升级 jakarta.servlet-api 6.0 + Tomcat10 | 包名与容器均违反基线 | 拒绝，保留 4.0.1 + Tomcat9 | 编译、部署正常 |
| 改用 SpringBoot3 简化部署 | 课程要求传统 Servlet/JSP + WAR | 拒绝，保持 Maven WAR 项目 | WAR 正常生成 |
| 使用 mysql:5.7 镜像 | 基线要求 MySQL8 | 改为 mysql:8.0 | 容器启动与建表成功 |
| 密码写入 compose 便于部署 | 安全与可复现性要求 | 改为 .env 环境变量注入 | 换密码后重启仍正常 |

## 6. 下一步三个目标

1. 完成“登录 → 门票列表 → 新增预约 → 核销 → 状态回显”完整闭环，加入两条业务规则。
2. 对 AI 生成的 DAO 与部署脚本做正确性/安全性/可维护性三层审查，记录至少 2 处修改。
3. 编写 Dockerfile、docker-compose.yml、DEPLOY.md，部署到非 IDE 环境并用手机/另一台电脑验证。
