# 测试目录说明

此目录用于存放项目构建过程中的测试代码和脚本，方便后续统一删除管理。

## 目录结构

- `api_test/` - API接口测试脚本
- `db_script/` - 数据库相关脚本
- `notes/` - 临时笔记

## 使用说明

### API测试
```bash
cd test/api_test
chmod +x test_login.sh
./test_login.sh
```

### 数据库脚本
```bash
mysql -u root -pWw@258058 < db_script/init_database.sql
```
