#!/bin/bash

echo "=========================================="
echo "Lab 5 Test Script"
echo "=========================================="
echo ""

echo "1. Test: Authorization Header Yok (401 bekleniyor)"
echo "----------------------------------------"
curl -v http://localhost:8080/test 2>&1 | grep -E "(HTTP|WWW-Authenticate|401)"
echo ""
echo ""

echo "2. Test: Geçersiz Kimlik Bilgileri (401 bekleniyor)"
echo "----------------------------------------"
curl -v -u wrong:wrong http://localhost:8080/test 2>&1 | grep -E "(HTTP|WWW-Authenticate|401)"
echo ""
echo ""

echo "3. Test: Geçerli Kimlik Bilgileri - admin:password (200 bekleniyor)"
echo "----------------------------------------"
curl -v -u admin:password http://localhost:8080/test 2>&1 | grep -E "(HTTP|Hello)"
echo ""
echo ""

echo "=========================================="
echo "Test Tamamlandı!"
echo "=========================================="
echo ""
echo "Sunucu loglarını kontrol et:"
echo "- Her istek için Request Time, Method, Path loglanmalı"
echo "- Her istek için Response Status loglanmalı"
echo "- Geçerli credentials ile 200 OK görünmeli"
echo "- Geçersiz credentials ile 401 Unauthorized görünmeli"

