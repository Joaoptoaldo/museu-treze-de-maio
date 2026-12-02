# Pendências — Módulo de Notícias (comparado ao enunciado)

> Levantado em 02/12/2026, comparando o código atual (`feed-museu-treze-maio/`) com o
> enunciado do trabalho e com `docs/requirements.md`. Apresentação: 09/12.

## 🔴 Bugs de regra de negócio (achados lendo o código)

1. **Falta tela de auto-cadastro (RF01)**
   O enunciado pede: *"o visitante pode se cadastrar como leitor, informando nome,
   e-mail e senha."* Hoje a `LoginView.fxml` só tem Entrar — não existe nenhuma tela
   pública de cadastro. A única forma de criar usuário é um admin já logado criar
   manualmente em "Usuários".
   - Onde mexer: criar `CadastroView.fxml` + `CadastroController`, com um botão/link
     na `LoginView` pra abrir essa tela. O cadastro deve sempre gravar perfil `LEITOR`
     (regra RN02), nunca deixar a pessoa escolher o perfil.

2. **Editor consegue editar/excluir notícias de outros editores (RN05 + RNF06)**
   Regra: *"O editor gerencia apenas as próprias notícias. O administrador gerencia
   todas."* O enunciado também cobra: *"O controle de acesso por perfil deve ser
   aplicado na lógica da aplicação, e não apenas escondendo botões."*
   Hoje `NoticiaController.recarregarTabela()` chama `dao.listar()` sem filtro, e
   `NoticiaDAO.atualizar()`/`excluir()` não conferem o autor. Um Editor vê e pode
   mexer nas notícias de qualquer outro Editor.
   - Onde mexer: em `NoticiaController`, se `Sessao.usuarioLogado.getPerfil().equals("EDITOR")`,
     filtrar a lista (ou criar `NoticiaDAO.listarPorAutor(autorId)` e usar quando não
     for admin). Também vale impedir no `onSalvar()`/`onExcluir()` editar notícia que
     não seja do próprio autor (dupla checagem, não só esconder o botão).

## 🟠 Requisitos técnicos obrigatórios (citados explicitamente no enunciado)

3. **Credenciais do banco direto no código (RNF07) — Concluído**
   `Db.java` tem usuário/senha do MySQL escritos no `.java`. O enunciado pede:
   *"Credenciais de acesso ao banco fora do código-fonte (arquivo de configuração),
   com um arquivo de exemplo no repositório."*
   - Onde mexer: criar `db.properties` (com a senha real, **não** commitar — colocar
     no `.gitignore`) e `db.properties.example` (sem a senha real, esse sim vai pro
     Git). `Db.java` passa a ler esse arquivo com `Properties`/`ClassLoader`.

4. **POO incompleta - Concluído** (pesa na nota do módulo funcional — 4,5 pontos)
   - ✅ **Feito (02/12):** classe abstrata `Entidade` (ideia original do Gabriel,
     trazida de um commit direto na `main` que tinha ficado incompleto e com um
     `@Override` faltando) com o campo `id` comum, estendida por `Usuario`,
     `Categoria` e `Noticia` — cada uma com seu próprio `getDescricao()`
     (herança + classe abstrata + polimorfismo resolvidos).
   - ⬜ Falta ainda: interface `Dao<T>` com `inserir/atualizar/excluir/listar`,
     implementada por `CategoriaDAO`, `NoticiaDAO`, `UsuarioDAO`.
   - ⬜ Falta ainda: corrigir o encapsulamento de `Sessao.usuarioLogado`, que hoje é
     `public static` (deveria ser `private` com métodos `get`/`set`/`logout`).

5. **Carga inicial de dados incompleta**
   O enunciado pede, para a Fase 2: *"scripts do banco de dados: criação das tabelas
   e carga inicial de dados (usuários de teste, categorias e algumas notícias de
   exemplo)."* O `banco.sql` hoje só tem as categorias. Faltam usuários de teste
   (um de cada perfil) e notícias de exemplo.
   - Atenção: a senha no banco precisa estar em hash BCrypt, não texto puro — não dá
     pra simplesmente escrever a senha no INSERT do SQL. Ou gera o hash antes e cola
     fixo no INSERT, ou cria esses usuários pelo próprio app (tela de Usuários) e
     depois exporta o banco com `mysqldump`.

## 🔵 Revisão do banco de dados (`banco.sql`)

> Conferido em 02/12/2026: as colunas usadas pelos DAOs (`CategoriaDAO`, `NoticiaDAO`,
> `UsuarioDAO`) batem exatamente com as tabelas `usuario`, `categoria` e `noticia` do
> script. **Não falta nenhuma tabela** — as 3 cobrem tudo que o escopo mínimo exige.
> Dois pontos de atenção, sem ser "tabela faltando":

6. **Imagem de capa guarda caminho absoluto do computador (risco na apresentação)**
   Em `NoticiaController.onEscolherImagem()`, o caminho completo do arquivo escolhido
   (ex. `C:\Users\Fulano\Pictures\foto.jpg`) é salvo direto na coluna `imagem_capa`.
   Funciona enquanto o banco é usado no mesmo computador onde a imagem foi escolhida,
   mas se o banco for aberto em **outro** computador (ex. na apresentação, em outra
   máquina), a imagem não é encontrada — o app já trata isso sem travar
   (`imgCapa.setVisible(false)`), só fica sem a foto.
   - Melhoria (opcional, não obrigatória): copiar a imagem escolhida para uma pasta
     `imagens/` dentro do projeto e salvar só o nome do arquivo, em vez do caminho
     absoluto.

7. **Carga inicial de dados** — ver item 5 acima (mesma pendência, só reforçando que é
   sobre dados, não sobre estrutura/tabelas).

## 🟡 Fase 1 — pendências de entrega (1,0 ponto)

8. **Diagrama entidade-relacionamento / modelo lógico do banco**
   Não encontrei nenhum arquivo de diagrama no repositório — só o texto em
   `docs/requirements.md`. O enunciado pede um diagrama (pode ser feito em
   dbdiagram.io, MySQL Workbench, draw.io, etc.) e salvo em `docs/`.

9. **Protótipo das telas**
   Não há protótipo separado das telas (ex. wireframe/Figma) — se o grupo for
   considerar as telas FXML já prontas como a entrega disso, confirmar com o
   professor se isso é aceito no lugar do protótipo.

## 🟢 Outras entregas do enunciado (fora do código)

10. **Relatório final** (0,5 ponto) — documento separado, não precisa estar no
    GitHub: identificação do grupo, atividades de cada integrante, link do GitHub,
    conclusões e dificuldades.

11. **Apresentação** (2,0 pontos, dia 09/12) — todos os integrantes precisam saber
    explicar qualquer parte do código.

## ✅ O que já está OK

- Java + JavaFX + Maven + MySQL + JDBC com `PreparedStatement` em tudo.
- Camadas `model` / `controller` / `view` / `dao`.
- Senha com hash BCrypt.
- Admin criado via código na primeira execução.
- Login, logout, editar próprios dados, ativar/desativar usuário.
- CRUD de notícias com rascunho/publicada/arquivada, data de publicação gravada ao
  publicar, destaque.
- CRUD de categorias, com bloqueio de exclusão se houver notícia vinculada (RN09).
- Feed: mais recentes primeiro, destaques no topo, filtro por categoria, busca por
  palavra-chave, visualização completa da notícia.
- Erros de banco mostram alerta ao usuário, sem derrubar o app.
- README com instruções de execução.
- Estrutura do banco de dados (`usuario`, `categoria`, `noticia`) correta e completa.
- `HelloApplication` renomeado para `MuseuApplication` (com `Launcher.java` e
  `pom.xml` ajustados).
- Classe abstrata `Entidade` finalizada (herança + polimorfismo com `getDescricao()`
  em `Usuario`, `Categoria` e `Noticia`).
- **Compatibilidade de JDK corrigida (02/12):** o `pom.xml` usava JavaFX `27.0.1`,
  que só roda em **JDK 25**, enquanto o projeto compila mirando Java 21
  (`<release>21</release>`). Quem tivesse JDK 21–24 instalado receberia erro ao
  rodar (`class file has wrong version`). Trocado para JavaFX `21.0.4`, compatível
  com qualquer JDK 21 ou mais novo — **todo mundo do grupo precisa ter pelo menos
  o JDK 21 instalado** para rodar o projeto.
