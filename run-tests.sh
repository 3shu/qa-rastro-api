#!/bin/bash

# API Rastro Test Automation - Helper Script

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Function to print colored messages
print_message() {
    echo -e "${BLUE}[API RASTRO]${NC} $1"
}

print_success() {
    echo -e "${GREEN}[SUCCESS]${NC} $1"
}

print_warning() {
    echo -e "${YELLOW}[WARNING]${NC} $1"
}

print_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# Function to display menu
show_menu() {
    echo ""
    echo "================================================"
    echo "   API Rastro - Test Automation Framework"
    echo "   Fase 1: Authentication Tests"
    echo "================================================"
    echo ""
    echo "1. Compile Project"
    echo "2. Run All Tests"
    echo "3. Run Smoke Tests"
    echo "4. Run Regression Tests"
    echo "5. Run Authentication Tests"
    echo "6. Generate Reports"
    echo "7. Open Reports"
    echo "8. Clean Project"
    echo "9. Run with Specific Environment"
    echo "0. Exit"
    echo ""
    echo -n "Select an option: "
}

# Function to compile project
compile_project() {
    print_message "Compiling project..."
    mvn clean compile
    if [ $? -eq 0 ]; then
        print_success "Project compiled successfully!"
    else
        print_error "Compilation failed!"
    fi
}

# Function to run all tests
run_all_tests() {
    print_message "Running all tests..."
    mvn clean verify
    if [ $? -eq 0 ]; then
        print_success "All tests completed!"
        open_reports
    else
        print_error "Tests failed!"
    fi
}

# Function to run smoke tests
run_smoke_tests() {
    print_message "Running smoke tests..."
    mvn verify -Dcucumber.filter.tags="@smoke"
    if [ $? -eq 0 ]; then
        print_success "Smoke tests completed!"
        open_reports
    else
        print_error "Smoke tests failed!"
    fi
}

# Function to run regression tests
run_regression_tests() {
    print_message "Running regression tests..."
    mvn verify -Dcucumber.filter.tags="@regression"
    if [ $? -eq 0 ]; then
        print_success "Regression tests completed!"
        open_reports
    else
        print_error "Regression tests failed!"
    fi
}

# Function to run authentication tests
run_auth_tests() {
    print_message "Running authentication tests..."
    mvn verify -Dcucumber.filter.tags="@authentication"
    if [ $? -eq 0 ]; then
        print_success "Authentication tests completed!"
        open_reports
    else
        print_error "Authentication tests failed!"
    fi
}

# Function to generate reports
generate_reports() {
    print_message "Generating Serenity reports..."
    mvn serenity:aggregate
    if [ $? -eq 0 ]; then
        print_success "Reports generated successfully!"
        open_reports
    else
        print_error "Report generation failed!"
    fi
}

# Function to open reports
open_reports() {
    if [ -f "target/site/serenity/index.html" ]; then
        print_message "Opening Serenity reports..."
        open target/site/serenity/index.html
    else
        print_warning "No reports found. Please run tests first."
    fi
}

# Function to clean project
clean_project() {
    print_message "Cleaning project..."
    mvn clean
    if [ $? -eq 0 ]; then
        print_success "Project cleaned successfully!"
    else
        print_error "Clean failed!"
    fi
}

# Function to run with specific environment
run_with_env() {
    echo ""
    echo "Available environments:"
    echo "1. local"
    echo "2. dev"
    echo "3. staging"
    echo ""
    echo -n "Select environment: "
    read env_choice
    
    case $env_choice in
        1) ENV="local" ;;
        2) ENV="dev" ;;
        3) ENV="staging" ;;
        *) 
            print_error "Invalid environment choice!"
            return
            ;;
    esac
    
    print_message "Running tests with environment: $ENV"
    mvn verify -Denv=$ENV
    
    if [ $? -eq 0 ]; then
        print_success "Tests completed with environment: $ENV"
        open_reports
    else
        print_error "Tests failed!"
    fi
}

# Main loop
while true; do
    show_menu
    read choice
    
    case $choice in
        1) compile_project ;;
        2) run_all_tests ;;
        3) run_smoke_tests ;;
        4) run_regression_tests ;;
        5) run_auth_tests ;;
        6) generate_reports ;;
        7) open_reports ;;
        8) clean_project ;;
        9) run_with_env ;;
        0) 
            print_message "Goodbye!"
            exit 0
            ;;
        *) 
            print_error "Invalid option. Please try again."
            ;;
    esac
    
    echo ""
    read -p "Press Enter to continue..."
done
