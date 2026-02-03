# Activity Progress Ingestion Service

## Overview

Upload e processamento de arquivos CSV para agregação, persistência e consulta.

## Arquitetura

Aplicação organizada através de componentes específicos para cada papel. 
Foram priorizados clareza, processamento por stream e extensibilidade. 

### Core Components

- **CSV Parser (`parser`)**  
  Leitura linha por linha convertendo em DTO. Uso de streaming para não sobrecarregar a memória.

- **Aggregator (`domain`)**  
  Agrega atividades planejadas e executadas usando uma chave composta. Atividades presentes apenas em um dos arquivos (planned ou executed)
  são agregadas normalmente, considerando valores ausentes como zero.

- **Ingestion Job (`service`)**  
  Obtem arquivo do storage, aciona o parser, faz batch para os resultados agregados e aciona persistência.

- **Persistence (`persistence`)**  
  Utiliza upserts com chave composta para reduzir chamadas ao banco.

- **Query Service (`service`)**  
  Queries implementadas utilizando SQL, pois mantem lógica do filtro explícita, também facilitando criação dos upserts.

- **Web Layer (`controller`, `templates`)**  
  Camada MVC para visualização da agregação.

---

### Tratamento de Inconsistências

- Arquivos `planned` e `executed` podem conter atividades distintas; valores ausentes são tratados como zero durante a agregação.
- Atividades são tratadas como texto e normalizadas no parsing para lidar com variações de escrita.
- Valores numéricos são processados com `BigDecimal` para preservar precisão. Arredondamento para duas casas decimais.
- A agregação é feita por chave natural, garantindo consistência mesmo com datas duplicadas ou fora de ordem.

### File Storage and Streaming

Upload realizado para o S3 usando presigned URLs. Sem acoplamento com upload na aplicação evitando trabalhar com grandes payloads.

Arquivos lidos do S3 por stream e processamento incremental. Permite manipular grandes arquivos com uso constante de memória.

Cada execução de dois novos arquivos planned e executed os associa por um upload id para controle da execução.

---

### Resumo do Fluxo

1. Usuário sobe os arquivos csv planned e executed para o S3.
2. Ingestão começa com ambos arquivos liberados.
3. Parse e agregação em memória por stream.
4. Resultados agregados são persistidos por batches através de upserts.
5. Interface de usuário consulta dados agregados e apresenta com opções de filtro.

## Possíveis Melhorias

- Interface web para upload dos arquivos utilizando os endpoints existentes
- Hash de arquivo para evitar upload duplicado
- Criação de índices no banco conforme padrões de consulta
- Paginação ou obrigatoriedade de filtros para evitar carregamento completo em cenários de grande volume de dados
- Criar fluxo para tratamento de registros que não puderam ser inseridos

## Como Executar

### Requisitos

- Java 17
- Maven
- Lombok (annotation processing habilitado na IDE)
- Docker (opcional, para banco de dados)
- Banco SQL (Postgres recomendado)

### Execução

1. Suba o banco de dados: **docker compose up**
2. Execute a aplicação: **mvn spring-boot:run**
3. A aplicação ficará disponível em http://localhost:8080/progress.

### Observações

- Java 17 é necessário.
- Lombok é utilizado para reduzir código boilerplate.

