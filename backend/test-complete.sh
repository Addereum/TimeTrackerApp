#!/bin/bash

echo "🚀 TimeTracker API Test"
echo "======================="

# Admin Login
echo -e "\n1️⃣ Admin Login:"
ADMIN_TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"fantafantafantafanta"}' | grep -o '"token":"[^"]*' | cut -d'"' -f4)
echo "✅ Token erhalten"

# Chef Login
echo -e "\n2️⃣ Chef Login:"
CHEF_TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"chef","password":"fantafantafantafanta"}' | grep -o '"token":"[^"]*' | cut -d'"' -f4)
echo "✅ Token erhalten"

# Mitarbeiter Login
echo -e "\n3️⃣ Mitarbeiter Login:"
MIT_TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"mitarbeiter","password":"fantafantafantafanta"}' | grep -o '"token":"[^"]*' | cut -d'"' -f4)
echo "✅ Token erhalten"

# Test Admin Endpoint
echo -e "\n4️⃣ Test Admin Endpoint:"
curl -s -X GET http://localhost:8080/api/test/admin \
  -H "Authorization: Bearer $ADMIN_TOKEN"
echo ""

# Test Chef Endpoint
echo -e "\n5️⃣ Test Chef Endpoint:"
curl -s -X GET http://localhost:8080/api/test/chef \
  -H "Authorization: Bearer $CHEF_TOKEN"
echo ""

# Test Mitarbeiter Endpoint
echo -e "\n6️⃣ Test Mitarbeiter Endpoint:"
curl -s -X GET http://localhost:8080/api/test/mitarbeiter \
  -H "Authorization: Bearer $MIT_TOKEN"
echo ""

echo -e "\n✨ All tests complete!"