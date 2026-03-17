#!/bin/bash

# Script para gestionar la aplicación Spring Boot

set -e

# Colores para output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

function print_header() {
    echo -e "${GREEN}╔════════════════════════════════════════╗${NC}"
    echo -e "${GREEN}║  Spring Boot Demo - Campus Lands      ║${NC}"
    echo -e "${GREEN}╔════════════════════════════════════════╗${NC}"
    echo ""
}

function print_success() {
    echo -e "${GREEN}✓ $1${NC}"
}

function print_error() {
    echo -e "${RED}✗ $1${NC}"
}

function print_warning() {
    echo -e "${YELLOW}⚠ $1${NC}"
}

function check_docker() {
    if ! command -v docker &> /dev/null; then
        print_error "Docker no está instalado"
        exit 1
    fi
    
    if ! command -v docker-compose &> /dev/null; then
        print_error "Docker Compose no está instalado"
        exit 1
    fi
    
    print_success "Docker y Docker Compose están instalados"
}

function start_app() {
    print_header
    echo "Iniciando aplicación..."
    echo ""
    
    check_docker
    
    print_warning "Construyendo y levantando contenedores..."
    docker-compose up -d --build
    
    echo ""
    print_success "Aplicación iniciada correctamente"
    echo ""
    echo "🌐 API disponible en: http://localhost:8080/api"
    echo "🗄️  MySQL disponible en: localhost:3307"
    echo ""
    echo "Ver logs: ./run.sh logs"
}

function stop_app() {
    print_header
    echo "Deteniendo aplicación..."
    
    docker-compose down
    
    print_success "Aplicación detenida"
}

function restart_app() {
    print_header
    echo "Reiniciando aplicación..."
    
    docker-compose restart
    
    print_success "Aplicación reiniciada"
}

function show_logs() {
    print_header
    echo "Mostrando logs (Ctrl+C para salir)..."
    echo ""
    
    docker-compose logs -f
}

function show_status() {
    print_header
    echo "Estado de los contenedores:"
    echo ""
    
    docker-compose ps
}

function clean_all() {
    print_header
    print_warning "⚠️  ADVERTENCIA: Esto eliminará todos los contenedores y volúmenes"
    echo "¿Estás seguro? (s/n)"
    read -r response
    
    if [[ "$response" =~ ^[Ss]$ ]]; then
        docker-compose down -v
        print_success "Limpieza completada"
    else
        print_warning "Operación cancelada"
    fi
}

function access_mysql() {
    print_header
    echo "Accediendo a MySQL..."
    echo ""
    
    docker exec -it springboot-mysql mysql -uroot -proot123 springboot_demo
}

function run_tests() {
    print_header
    echo "Ejecutando pruebas de la API..."
    echo ""
    
    # Verificar que la app esté corriendo
    if ! docker ps | grep -q springboot-app; then
        print_error "La aplicación no está corriendo. Inicia con: ./run.sh start"
        exit 1
    fi
    
    API_URL="http://localhost:8080/api"
    
    echo "1. Probando endpoint de categorías..."
    curl -s "$API_URL/categorias" > /dev/null && print_success "GET /categorias - OK" || print_error "GET /categorias - FAIL"
    
    echo "2. Probando endpoint de productos..."
    curl -s "$API_URL/productos" > /dev/null && print_success "GET /productos - OK" || print_error "GET /productos - FAIL"
    
    echo ""
    print_success "Pruebas completadas"
}

function show_help() {
    print_header
    echo "Uso: ./run.sh [comando]"
    echo ""
    echo "Comandos disponibles:"
    echo "  start     - Iniciar la aplicación"
    echo "  stop      - Detener la aplicación"
    echo "  restart   - Reiniciar la aplicación"
    echo "  logs      - Ver logs en tiempo real"
    echo "  status    - Ver estado de contenedores"
    echo "  clean     - Eliminar contenedores y volúmenes"
    echo "  mysql     - Acceder a la consola de MySQL"
    echo "  test      - Ejecutar pruebas básicas de la API"
    echo "  help      - Mostrar esta ayuda"
    echo ""
    echo "Ejemplos:"
    echo "  ./run.sh start"
    echo "  ./run.sh logs"
    echo ""
}

# Main
case "$1" in
    start)
        start_app
        ;;
    stop)
        stop_app
        ;;
    restart)
        restart_app
        ;;
    logs)
        show_logs
        ;;
    status)
        show_status
        ;;
    clean)
        clean_all
        ;;
    mysql)
        access_mysql
        ;;
    test)
        run_tests
        ;;
    help|--help|-h)
        show_help
        ;;
    *)
        print_error "Comando no reconocido: $1"
        echo ""
        show_help
        exit 1
        ;;
esac
