# README - ESG Carbon Calculator

## Introdução

O ESG Carbon Calculator é um projeto de tecnologia sustentável desenvolvido com base em práticas reais de DevOps e engenharia de software corporativa, com foco na mensuração e mitigação de impactos ambientais.

A aplicação foi construída em Java Spring Boot, integrada a pipelines automatizados de Integração Contínua (CI) e Entrega Contínua (CD) utilizando GitHub Actions, além de contar com containerização e orquestração via Docker Compose.

O sistema tem como objetivo oferecer uma solução prática e escalável para o cálculo da pegada de carbono de empresas, gerando relatórios, classificações ESG e recomendações automatizadas de sustentabilidade. A arquitetura foi projetada para ambientes reais de desenvolvimento, homologação (staging) e produção, com foco em desempenho, segurança e confiabilidade.

---

## Objetivos

* Criar um pipeline de **CI/CD funcional** com GitHub Actions.
* Containerizar a aplicação utilizando **Docker**.
* Orquestrar múltiplos ambientes via **Docker Compose** (dev, staging, prod).
* Automatizar o build, os testes e o deploy.
* Entregar documentação técnica e evidências visuais de execução.

---

## Ferramentas e Tecnologias Utilizadas

| Categoria       | Ferramenta / Versão   |
| --------------- | --------------------- |
| Linguagem       | Java 17               |
| Framework       | Spring Boot 3.1.5     |
| Banco de Dados  | PostgreSQL 15         |
| Containerização | Docker                |
| Orquestração    | Docker Compose        |
| CI/CD           | GitHub Actions        |
| Documentação    | Swagger / OpenAPI 3.0 |
| Testes          | JUnit 5               |
| Build Tool      | Maven                 |

---

## Estrutura do Projeto

```
esg-carbon-calculator/
├── src/                      # Código-fonte Java
├── .github/workflows/        # Pipeline CI/CD
├── scripts/                  # Scripts de automação e testes
├── Dockerfile                # Containerização da aplicação
├── docker-compose.yml        # Orquestração dos ambientes
├── pom.xml                   # Configuração do Maven
├── README.md                 # Documentação técnica
└── images/                   # Evidências visuais (prints)
```

---

## Containerização

A aplicação foi empacotada com **Docker** em um *multi-stage build*, permitindo imagens leves e seguras.

* **Imagem base:** `eclipse-temurin:17-jre-alpine`
* **Usuário não-root** criado para execução segura.
* **Healthcheck** configurado para `/api/v1/carbon/health`.
* **Ambientes isolados** definidos no `docker-compose.yml`:

  * `app-dev` (porta 8080)
  * `app-staging` (porta 8081)
  * `app-prod` (porta 8082)

---

## Pipeline CI/CD

O pipeline do GitHub Actions automatiza todas as etapas de integração e entrega.

### Etapas Principais

1. **Build**: Compila o projeto e gera o `.jar`.
2. **Test**: Executa testes unitários via JUnit.
3. **Docker Build**: Cria imagem Docker e verifica containers.
4. **Smoke Tests**: Valida endpoints ativos em dev/staging/prod.
5. **Deployment Report**: Gera relatório automático de deploy.

**Arquivo do pipeline:** `.github/workflows/ci-cd-pipeline.yml`

---

## Como Executar Localmente

### Pré-requisitos

* Java 17
* Docker e Docker Compose
* Git

### Passos

1. **Clonar o repositório:**

```bash
git clone https://github.com/franciellylima/esg-carbon-calculator.git
cd esg-carbon-calculator
```

2. **Executar a aplicação via Docker Compose:**

```bash
docker-compose up -d --build
```

3. **Acessar os endpoints:**
   | Ambiente | URL |
   |-----------|-----|
   | Development | [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html) |
   | Staging | [http://localhost:8081/api/v1/carbon/health](http://localhost:8081/api/v1/carbon/health) |
   | Production | [http://localhost:8082/api/v1/carbon/health](http://localhost:8082/api/v1/carbon/health) |

---

## Endpoints Principais

| Método | Endpoint                        | Descrição                      |
| ------ | ------------------------------- | ------------------------------ |
| GET    | `/api/v1/carbon/health`         | Verifica status da API         |
| POST   | `/api/v1/carbon/calculate`      | Calcula pegada de carbono      |
| GET    | `/api/v1/carbon/reports/{cnpj}` | Lista relatórios por empresa   |
| GET    | `/api/v1/carbon/info`           | Exibe informações da aplicação |

---

## Evidências

### 1. Containers em execução

![Containers](images/dockerps.png)

### 2. Swagger (ambiente dev)

![Swagger](images/swagger.png)

### 3. Cálculo de emissões

![Cálculo](images/calculo.jpg)
![Cálculo 2](images/calculo2.jpg)

### 4. Ambientes ativos

![Staging](images/staging.jpg)
![Production](images/production.jpg)

### 5. GIT 

![GIT](images/git.jpg)
---

## Conclusão

O projeto **ESG Carbon Calculator** integra todas as práticas essenciais de DevOps, demonstrando o ciclo completo de desenvolvimento, integração e entrega automatizada. O uso de **GitHub Actions**, **Docker** e **Spring Boot** garantiu escalabilidade, rastreabilidade e confiabilidade para o sistema, atendendo a todos os requisitos da atividade avaliativa.
