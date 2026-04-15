#!/bin/bash

GATEWAY="http://localhost:9090"
API_KEY="a1b2c3d4e5f6a1b2c3d4e5f6a1b2c3d4e5f6a1b2c3d4e5f6a1b2c3d4e5f6a1b2"
AUTH_HEADER="-H X-API-KEY:$API_KEY"
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m'

test_endpoint() {
    local method=$1
    local path=$2
    local data=$3
    local description=$4
    local headers=$5

    echo -e "\n${YELLOW}[$method] $description${NC}"
    echo -e "${YELLOW}URL: $GATEWAY$path${NC}"
    
    if [ -n "$data" ]; then
        echo "Body: $data"
    fi

    if [ -n "$data" ]; then
        response=$(curl -s -w "\n%{http_code}" -X "$method" \
            -H "Content-Type: application/json" \
            -H "X-API-KEY: $API_KEY" \
            $([ -n "$headers" ] && echo "$headers") \
            -d "$data" \
            "$GATEWAY$path" 2>&1)
    else
        response=$(curl -s -w "\n%{http_code}" -X "$method" \
            -H "Content-Type: application/json" \
            -H "X-API-KEY: $API_KEY" \
            $([ -n "$headers" ] && echo "$headers") \
            "$GATEWAY$path" 2>&1)
    fi

    http_code=$(echo "$response" | tail -1)
    body=$(echo "$response" | sed '$d')

    if [ "$http_code" -ge 200 ] && [ "$http_code" -lt 300 ]; then
        echo -e "Status: ${GREEN}$http_code${NC}"
    else
        echo -e "Status: ${RED}$http_code${NC}"
    fi
    echo "$body" | python3 -m json.tool 2>/dev/null || echo "$body"
}

echo "============================================"
echo " TESTING API THROUGH GATEWAY (port 9090)"
echo "============================================"

# ==================== AUTH SERVICE ====================
echo -e "\n${NC}============================================"
echo -e "${NC} AUTH SERVICE (port 8087)"
echo -e "============================================"

test_endpoint "POST" "/auth/register" \
    '{"username":"testuser","password":"password123","email":"test@example.com","role":"USER"}' \
    "Register a new user"

test_endpoint "POST" "/auth/validate" \
    '{"username":"testuser","password":"password123"}' \
    "Validate user credentials"

test_endpoint "GET" "/auth/validate-key" \
    "" \
    "Validate API key (no key)"

test_endpoint "GET" "/auth/validate-key" \
    "" \
    "Validate API key (with key)"

test_endpoint "GET" "/auth/users" "" "Get all users"

# ==================== ACCOMODATION SERVICE ====================
echo -e "\n${NC}============================================"
echo -e "${NC} ACCOMODATION SERVICE (port 8081)"
echo -e "============================================"

# Create an address first
test_endpoint "POST" "/units/addresses" \
    '{"street":"Test Street 1","city":"Belgrade","country":"Serbia","postalCode":"11000"}' \
    "Create address"

# Create a facility
test_endpoint "POST" "/facilities" \
    '{"name":"Test Facility","description":"A test facility","address":{"street":"Test Street 1","city":"Belgrade","country":"Serbia","postalCode":"11000"}}' \
    "Create facility"

# Create a unit
test_endpoint "POST" "/units" \
    '{"name":"Test Unit","description":"A test unit","type":"APARTMENT","basePrice":100.0,"addressId":1}' \
    "Create unit"

test_endpoint "GET" "/units/1" "" "Get unit by ID"
test_endpoint "GET" "/units" "" "Filter all units"
test_endpoint "GET" "/facilities" "" "Get all facilities"
test_endpoint "GET" "/addresses" "" "Get all addresses"

# ==================== MAINTENANCE SERVICE ====================
echo -e "\n${NC}============================================"
echo -e "${NC} MAINTENANCE SERVICE (port 8082)"
echo -e "============================================"

# Create a worker
test_endpoint "POST" "/workers" \
    '{"firstName":"John","lastName":"Worker","specialty":"Plumber"}' \
    "Create worker"

test_endpoint "GET" "/workers" "" "Get all workers"
test_endpoint "GET" "/workers/1" "" "Get worker by ID"
test_endpoint "GET" "/workers?specialty=Plumber" "" "Filter workers by specialty"

# Create a task
test_endpoint "POST" "/workers/tasks" \
    '{"taskName":"Fix sink","estimatedDurationHours":2}' \
    "Create task"

test_endpoint "GET" "/workers/tasks" "" "Get all tasks"
test_endpoint "GET" "/workers/tasks/1" "" "Get task by ID"

# Create a work order
test_endpoint "POST" "/work-orders" \
    '{"unitId":1,"workerId":1,"taskId":1,"scheduledFor":"2026-05-01T09:00:00"}' \
    "Create work order"

test_endpoint "GET" "/work-orders" "" "Get all work orders"
test_endpoint "GET" "/work-orders/1" "" "Get work order by ID"

# ==================== DIRECT SERVICE TESTS ====================
echo -e "\n${NC}============================================"
echo -e "${NC} DIRECT SERVICE TESTS (bypass gateway)"
echo -e "============================================"

echo -e "\n${YELLOW}Auth Service (8087)${NC}"
curl -s -H "X-API-KEY: $API_KEY" http://localhost:8087/auth/users | python3 -m json.tool 2>/dev/null || curl -s http://localhost:8087/auth/users

echo -e "\n${YELLOW}Accomodation Service (8081)${NC}"
curl -s -H "X-API-KEY: $API_KEY" http://localhost:8081/units | python3 -m json.tool 2>/dev/null || curl -s http://localhost:8081/units

echo -e "\n${YELLOW}Maintenance Service (8082)${NC}"
curl -s -H "X-API-KEY: $API_KEY" http://localhost:8082/workers | python3 -m json.tool 2>/dev/null || curl -s http://localhost:8082/workers

echo -e "\n${GREEN}============================================"
echo -e " DONE"
echo -e "============================================${NC}"
