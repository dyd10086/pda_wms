#!/bin/bash
# API测试脚本

BASE_URL="http://localhost:8080/api"

echo "========== 仓库管理系统 API 测试 =========="
echo ""

# 测试登录接口
echo "1. 测试登录接口..."
echo "请求: POST $BASE_URL/auth/login"
echo "参数: {\"username\":\"admin\",\"password\":\"123456\"}"
echo ""

response=$(curl -s -X POST "$BASE_URL/auth/login" \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"123456"}')

echo "响应:"
echo "$response" | python3 -m json.tool 2>/dev/null || echo "$response"

echo ""
echo "========== 测试完成 =========="
