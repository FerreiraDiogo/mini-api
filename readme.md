# Mini API - Sinatra

Esta aplicação foi desenvolvida como parte do Desafio Técnico Sinatra Mini, cujo objetivo é
expandir um SaaS fictício e simplificado para gestão de vendas de múltiplas lojas.
O foco da implementação está na análise de dados de vendas, oferecendo endpoints REST
para geração de relatórios, identificação de padrões temporais e agregações estatísticas,
priorizando clareza, correção funcional e organização do código.

## Tecnologias Utilizadas
 - Java 17
 - Spring Boot 3.2.12
 - Spring Data JPA
 - Lombok
 - H2 Database

Além das tecnogias acima, as seguintes dependências foram adicionadas ao projeto:
 
- OpenAPI 2.1.0 (Swagger) - Para documentação da API
- mapstruct 1.6.3 - Gerador de código para mapeamento entre objetos
- opencsv 5.9 - Biblioteca para manipulação de arquivos CSV

## Arquitetura do Projeto
A aplicação segue uma arquitetura em camadas, inspirada na arquitetura hexagonal
composta por 3 pacotes princiais:

- Domain: Para armazenar os modelos de domínio. Neste projeto contém apenas o sub pacote Model que armazena as entidades do domínio.
- Application: Contém as portas e serviços da aplicação. As portas definem as interfaces para  a comunicação do domínio/aplicação com o mundo externo, enquanto os serviços implementam a lógica de negócio. Contém os seguintes sub pacotes:
  - ports: Define as interfaces para comunicação com o domínio.
  - service: Implementa a lógica de negócio da aplicação.
  - exception: Define as exceções personalizadas da aplicação.
  - dto: Contém os Data Transfer Objects (DTOs) usados para transferência de dados entre camadas.
- Infrastructure: Responsável pela implementação das adaptações necessárias para a comunicação com sistemas externos, como bancos de dados e serviços de terceiros. Contém sub pacotes para repositórios, mapeadores e configuração do banco de dados.Composto pelos seguintes sub pacotes:
  - config: Armazena classes de configuração do sistema.
  - controller: Implementa os controladores REST para expor os endpoints da API.
  - mapper: Contém os mapeadores para conversão entre entidades e DTOs.
  - repository: Implementa os repositórios para persistência de dados.
  - request: Contém classes para manipulação de requisições externas.
  - response: Contém classes para manipulação de respostas externas.

Além da organização de pacotes, a aplicação segue a premissa de manter o fluxo de dependências fluíndo das camadas externas(infrastructure) em direção às internas, buscando isolar as regras de negócio de detalhes de infraestrutura
e tecnologias externas.

## Implementação dos Requisitos
A aplicação implementa os seguintes requisitos do desafio técnico:

### API de Exportação de Relatório de Vendas
Exposta através do endpoint `GET /relatorios/vendas/csv`, gera um relatório de vendas em formato CSV. A  API aceita os seguintes parâmetros de consulta: 
 - nomeLoja(string) - nome da loja da qual se deseja obter o relatório
 - inicioPeriodo(data : "YYYY-MM-DD'T'HH:mm:ss.SSS'Z'") timestamp representando a data de ínicio do periódo sobre o qual se deseja obter o relatorio de vendas
 - fimPeriodo(data : "YYYY-MM-DD'T'HH:mm:ss.SSS'Z'") timestamp representando a data de fim do periódo sobre o qual se deseja obter o relatorio de vendas
 - fusoHorario(string) - fuso horário no formato IANA (ex: "America/Sao_Paulo") para ajuste das datas de início e fim do período

Caso nenhuma venda seja localizada no período especificado, a API retorna com o status HTTP 204 para indicar ausência de dados. Caso contrário, retorna o arquivo CSV com o relatório de vendas.
Os dados do relatório são obtidos por uma consulta ao banco de dados que agrupa as vendas por dia e soma
valores de vendas, tirando vantagem das funções de agregação do banco para obter os dados já estruturados para o relatório.
A escrita do arquivo CSV é realizada utilizando a biblioteca OpenCSV para abstrair a complexidade da escrita do arquivo.

### API para Identificar o Maior Intervalo Sem Vendas
Exposta através do endpoint `GET /relatorios/vendas/maior-intervalo-sem-vendas`, identifica o maior intervalo de tempo sem vendas para uma loja específica. A API aceita os seguintes parâmetros de consulta:
- nomeLoja(string) - nome da loja da qual se deseja obter o relatório
- inicioPeriodo(data : "YYYY-MM-DD'T'HH:mm:ss.SSS'Z'") timestamp representando a data de ínicio do periódo sobre o qual se deseja obter o relatorio de vendas
- fimPeriodo(data : "YYYY-MM-DD'T'HH:mm:ss.SSS'Z'") timestamp representando a data de fim do periódo sobre o qual se deseja obter o relatorio de vendas

Caso nenhuma venda seja localizada no período especificado, a API retorna com o status HTTP 204 indicando que nenhum dado foi localizado.
Caso contrário, retorna um JSON com a data de início e data do fim do maior intervalo sem vendas localizado.
O cálculo do maior intervalo sem vendas é realizado através de uma consulta ao banco de dados que retorna todas 
as vendas no período especificado, já ordenadas por data, e em seguida o serviço processa os dados para identificar 
o maior intervalo entre as datas das vendas. O cálculo da duração do intervalo é feito em código para manter flexibilidade da regra de negócio e evitar acoplamento excessivo à camada de persistência. Caso haja apenas uma venda no período, o intervalo tera como data de início a 
a data da venda e como data de fim a data fornecida como fim do período.

### API para Identificar o Dia com Menor Venda
Exposta através do endpoint `GET /relatorios/vendas/menor-venda`, identifica o dia com a menor venda para uma loja específica. A API aceita os seguintes parâmetros de consulta:
- nomeLoja(string) - nome da loja da qual se deseja obter o relatório
- inicioPeriodo(data : "YYYY-MM-DD'T'HH:mm:ss.SSS'Z'") timestamp representando a data de ínicio do periódo sobre o qual se deseja obter o relatorio de vendas
- fimPeriodo(data : "YYYY-MM-DD'T'HH:mm:ss.SSS'Z'") timestamp representando a data de fim do periódo sobre o qual se deseja obter o relatorio de vendas
- fusoHorario(string) - fuso horário no formato IANA (ex: "America/Sao_Paulo") para ajuste das datas de início e fim do período

A API  retorna um JSON com a data e o valor total de vendas naquele dia. O cálculo do dia com menor venda é 
realizado através de uma consulta ao banco de dados que agrupa as vendas por dia e soma os valores, 
retornando o dia com o menor valor total. A consulta tira vantagem das funções de ordenação e agregação do banco 
para obter o dia correto. 

### API de Média de Vendas Diárias por Dia da Semana
Exposta através do endpoint `GET /relatorios/vendas/media-diaria-por-dia-semana`, calcula a média de vendas diárias por dia da semana para uma loja específica. A API aceita os seguintes parâmetros de consulta:
- nomeLoja(string) - nome da loja da qual se deseja obter o relatório
- inicioPeriodo(data : "YYYY-MM-DD'T'HH:mm:ss.SSS'Z'") timestamp representando a data de ínicio do periódo sobre o qual se deseja obter o relatorio de vendas
- fimPeriodo(data : "YYYY-MM-DD'T'HH:mm:ss.SSS'Z'") timestamp representando a data de fim do periódo sobre o qual se deseja obter o relatorio de vendas
- fusoHorario(string) - fuso horário no formato IANA (ex: "America/Sao_Paulo") para ajuste das datas de início e fim do período

A API retorna um JSON com a média de vendas diárias para cada dia da semana (segunda a domingo).
Os dados para o cálculo são obtidos através de uma consulta ao banco de dados que agrupa as vendas por dia da semana e  soma os valores.
O agrupamento em semanas é feito em código pensando em manter a flexibilidade da regra de negócio e evitar acoplamento ao banco de dados.

## Decisões de design adotadas

### Agrupamento de casos de uso em classes de serviço
Por se tratar de um projeto pequeno, optei por agrupar os casos
de uso correlacionados em uma única classe de serviço para cada( ClienteService, PedidoService...) a fim de reduzir a quatidade
de classes e facilitar a navegação no código.Em um cenário de crescimento, essa abordagem poderia ser revisada para separar casos de uso mais complexos em serviços específicos.

### Agrupamento de endpoints em controladores
Similarmente ao agrupamento dos casos de uso em classes de serviço, optei por agrupar os endpoints em controladores
relacionados ( RelatorioVendasController ) para reduzir a quantidade de classes e facilitar a navegação no código.

### Retorno de HTTP 204 para ausência de dados
Para os endpoints que retornam dados de vendas, optei por retornar o status HTTP 204(No Content) quando não há dados a serem retornados.
Essa decisão foi tomada para indicar claramente ao cliente que a requisição foi bem sucedida, mas não há dados disponíveis,
em vez de retornar um JSON vazio ou nulo, o que poderia ser interpretado de forma ambígua. A escolha do 204 ao invés do 404
também reforça a ideia de que o recurso existe, mas não há dados no momento.

### Segregação dos repositórios
O uso de um ORM permite separar a lógica de negócio dos detalhes de persistência.
Os repositórios concentram o acesso aos dados, evitando que a camada de serviços
dependa diretamente de detalhes da tecnologia utilizada. Essa abordagem visa minimizar o acoplamento à JPA
e minimizar o impacto de mudanças futuras na tecnologia de persistência.
