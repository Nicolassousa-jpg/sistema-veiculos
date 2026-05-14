# 🚗 Sistema Automotivo – Gestão de Estoque de Veículos

Sistema CRUD orientado a objetos para gestão de estoque de veículos em concessionárias, desenvolvido em **Java + Spring Boot** com persistência em **MySQL**.

---

## 📋 Sobre o Projeto

Este sistema permite o gerenciamento completo de veículos em uma concessionária, oferecendo cadastro, consulta, atualização e remoção de veículos, marcas e modelos. Possui também filtros avançados por marca, modelo, ano, faixa de preço e status de disponibilidade.

---

## 🛠️ Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.2**
- **Spring Data JPA**
- **MySQL 8**
- **Lombok**
- **Maven**

---

## 📁 Estrutura do Projeto

```
src/main/java/com/concessionaria/veiculos/
├── VeiculosApplication.java
├── model/
│   ├── EntidadeBase.java
│   ├── StatusVeiculo.java
│   ├── Marca.java
│   ├── Modelo.java
│   └── Veiculo.java
├── repository/
│   ├── MarcaRepository.java
│   ├── ModeloRepository.java
│   └── VeiculoRepository.java
├── service/
│   ├── MarcaService.java
│   ├── ModeloService.java
│   └── VeiculoService.java
└── controller/
    ├── MarcaController.java
    ├── ModeloController.java
    └── VeiculoController.java
```

---

## ⚙️ Configuração e Execução

### Pré-requisitos
- Java 17 instalado
- MySQL 8 ou XAMPP rodando
- Maven instalado (ou usar o `mvnw` incluído)

### 1. Clone o repositório
```bash
git clone https://github.com/Nicolassousa-jpg/sistema-veiculos.git
cd sistema-veiculos
```

### 2. Crie o banco de dados
No MySQL, crie um banco chamado `concessionaria`:
```sql
CREATE DATABASE concessionaria;
```

### 3. Configure o `application.properties`
Em `src/main/resources/application.properties`, ajuste usuário e senha do MySQL:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/concessionaria
spring.datasource.username=root
spring.datasource.password=
```

### 4. Execute o projeto
```bash
./mvnw spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

---

## 📌 Endpoints da API

### 🏷️ Marcas
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/marcas` | Lista todas as marcas |
| GET | `/api/marcas/{id}` | Busca marca por ID |
| POST | `/api/marcas` | Cadastra nova marca |
| DELETE | `/api/marcas/{id}` | Remove marca |

### 🚙 Modelos
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/modelos` | Lista todos os modelos |
| GET | `/api/modelos/marca/{marcaId}` | Lista modelos por marca |
| POST | `/api/modelos` | Cadastra novo modelo |
| DELETE | `/api/modelos/{id}` | Remove modelo |

### 🚗 Veículos
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/veiculos` | Lista todos os veículos |
| GET | `/api/veiculos/{id}` | Busca veículo por ID |
| POST | `/api/veiculos` | Cadastra novo veículo |
| PUT | `/api/veiculos/{id}` | Atualiza veículo |
| DELETE | `/api/veiculos/{id}` | Remove veículo |
| GET | `/api/veiculos/filtrar` | Filtra veículos (marca, modelo, ano, preço, status) |

---

## 📝 Exemplo de Uso

### Cadastrar um veículo
```http
POST http://localhost:8080/api/veiculos
Content-Type: application/json

{
  "modelo": { "id": 1 },
  "ano": 2023,
  "cor": "Prata",
  "preco": 135000.00,
  "quilometragem": 15000,
  "status": "DISPONIVEL"
}
```

### Filtrar veículos
```http
GET http://localhost:8080/api/veiculos/filtrar?precoMin=100000&precoMax=200000&status=DISPONIVEL
```

---

## 🎓 Conceitos de POO Aplicados

- **Encapsulamento:** atributos privados com getters/setters via Lombok
- **Herança:** classe abstrata `EntidadeBase` herdada pelas entidades
- **Polimorfismo:** uso de interfaces do Spring Data JPA
- **Abstração:** separação em camadas (Model, Repository, Service, Controller)

---

## 📄 Licença

Projeto acadêmico desenvolvido para fins educacionais.

---

## 👨‍💻 Autor

**Nicolas de Sousa Oliveira**
