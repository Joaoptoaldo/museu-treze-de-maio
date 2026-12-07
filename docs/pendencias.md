# Pendências — Módulo de Notícias (comparado ao enunciado)

> Levantado em 02/12/2026, revisado em 07/12/2026 depois dos PRs #3 a #8.
> Apresentação: 09/12.

## ✅ Resolvido desde a última revisão

1. **Auto-cadastro de leitores (RF01) — Concluído**
   - Tela `CadastroView.fxml` + `CadastroController`, acessível pela `LoginView`.
   - `UsuarioDAO.cadastrarLeitor()` grava sempre perfil `LEITOR` (RN02), sem deixar
     escolher o perfil. Validação de campos, e-mail e senha, hash BCrypt.

2. **Restrição de notícias por autor (RN05 + RNF06) — Concluído**
   - `NoticiaDAO.listarPorAutor()`, `atualizarDoAutor()` e `excluirDoAutor()`
     checam `autor_id` direto no SQL (`WHERE id = ? AND autor_id = ?`), não só na tela.
   - Editor só vê/edita/exclui as próprias notícias; administrador gerencia todas.
   - Conferido no código: a checagem é de verdade (nível de dados), não só visual.

3. **Credenciais do banco fora do código (RNF07) — Concluído**
   - `Db.java` lê de `db.properties` (gitignorado), com `db.properties.example`
     versionado como modelo, e aceita sobrescrita por variáveis de ambiente
     (`DB_URL`, `DB_USER`, `DB_PASSWORD`). Bem feito, até mais completo que o pedido.

4. **POO completa — Concluído**
   - Classe abstrata `Entidade` (id comum) estendida por `Usuario`, `Categoria`,
     `Noticia`, cada uma com `getDescricao()` próprio (herança + polimorfismo).
   - Interface `Dao<T>` implementada por `UsuarioDAO`, `CategoriaDAO`, `NoticiaDAO`.
   - `Sessao` corrigida: campo privado + `getUsuarioLogado()`/`setUsuarioLogado()`/
     `logout()` (encapsulamento).

5. **Carga inicial de dados — Concluída**
   - `banco.sql`: só estrutura (banco + tabelas).
   - `dados_iniciais.sql`: 5 categorias, 3 usuários de teste (admin/editor/leitor,
     senhas com hash BCrypt de verdade) e 3 notícias de exemplo (2 publicadas, 1
     rascunho). README explica a ordem certa de execução dos dois scripts.

6. **Protótipo das telas (Fase 1) — Dispensado pelo professor**
   - O wireframe (`docs/prototipo-telas.html`) foi removido: o professor orientou que
     não é necessário protótipo, apenas as telas finais da aplicação.
   - A fazer: tirar prints das telas finais e colocar em `docs/imagens/`, para
     incluir no README.

## 🟡 Ainda falta

7. **Diagrama entidade-relacionamento / modelo lógico do banco**
   Continua sem nenhum arquivo de diagrama no repositório (nem em `docs/`, nem em
   nenhuma outra pasta). O enunciado pede isso na Fase 1 (1,0 ponto). Pode ser
   feito rápido em dbdiagram.io, MySQL Workbench ou draw.io, com as 3 tabelas
   (`usuario`, `categoria`, `noticia`) e as duas FKs já existentes.

8. **Controle de acesso nas telas de Categorias e Usuários (RF06 / RNF06) — Concluído (07/12)**
   - `CategoriaController` e `UsuarioController` agora conferem se o usuário logado é
     `ADMIN` ao abrir a tela, ao salvar e ao excluir (método `verificarAdmin()`), no
     mesmo padrão do `NoticiaController`. Antes só o menu escondia os botões.

9. **Destaque apenas em notícias publicadas (RN08) — Concluído (07/12)**
   - O `validar()` do `NoticiaController` recusa salvar uma notícia marcada como
     destaque se a situação não for `PUBLICADA`.

10. **Admin não pode remover o próprio perfil de administrador — Concluído (07/12)**
    - O sistema já impedia o admin de se desativar, mas deixava ele trocar o próprio
      perfil para Editor ou Leitor, o que podia deixar o sistema sem nenhum
      administrador. Agora o `UsuarioController` bloqueia isso também.

11. **Falta de `db.properties` não derruba mais a aplicação (RNF10) — Concluído (07/12)**
    - Antes, sem o arquivo de configuração, a aplicação fechava ao abrir. Agora o
      `Db` transforma o erro de configuração em `SQLException`, que todas as telas já
      tratam com um alerta, e o `MuseuApplication` mostra o aviso e segue para a tela
      de login.

## 🔵 Observações (não bloqueiam nota, mas vale saber)

12. **Senha de laboratório ficou exposta no histórico do Git**
   O commit `c879fdf` chegou a colocar a senha real (`laboratorio`) dentro do
   arquivo de *exemplo* (`db.properties.example`), que é público. Foi corrigida
   depois (commit `cc7b8b3`, trocada por `sua-senha-aqui`), mas a senha antiga
   continua visível pra sempre no histórico de commits do GitHub. Como parece ser
   uma senha padrão de laboratório da faculdade (não uma credencial sigilosa de
   verdade), o risco é baixo — mas é bom o grupo saber, e não reaproveitar essa
   senha em nada sensível daqui pra frente.

13. **Imagem de capa guarda caminho absoluto do computador**
   Em `NoticiaController.onEscolherImagem()`, o caminho completo do arquivo
   (ex. `C:\Users\Fulano\Pictures\foto.jpg`) é salvo na coluna `imagem_capa`. Só
   funciona no mesmo computador onde a imagem foi escolhida — se o banco for usado
   em outra máquina (ex. na apresentação), a imagem não aparece (o app já trata
   isso sem travar, só fica sem foto). Melhoria opcional: copiar a imagem para uma
   pasta `imagens/` do projeto e salvar só o nome do arquivo.

## 🟢 Outras entregas do enunciado (fora do código)

14. **Relatório final** (0,5 ponto) — documento separado, não precisa estar no
    GitHub: identificação do grupo, atividades de cada integrante, link do GitHub,
    conclusões e dificuldades.

15. **Apresentação** (2,0 pontos, dia 09/12) — todos os integrantes precisam saber
    explicar qualquer parte do código.

## ✅ Resumo geral — o que já está OK

- Java 21 + JavaFX 21.0.4 + Maven + MySQL + JDBC com `PreparedStatement` em tudo.
- Camadas `model` / `controller` / `view` / `dao`.
- POO completa: encapsulamento, herança, polimorfismo, classe abstrata, interface.
- Login, logout, auto-cadastro de leitor, editar próprios dados, ativar/desativar
  usuário, admin inicial via código.
- CRUD de notícias com rascunho/publicada/arquivada, data de publicação gravada ao
  publicar, destaque, restrição por autor.
- CRUD de categorias, com bloqueio de exclusão se houver notícia vinculada (RN09).
- Feed: mais recentes primeiro, destaques no topo, filtro por categoria, busca por
  palavra-chave, visualização completa da notícia.
- Credenciais do banco fora do código-fonte, com arquivo de exemplo.
- Carga inicial de dados completa (usuários de teste + notícias de exemplo).
- Erros de banco mostram alerta ao usuário, sem derrubar o app.
- README completo, com passo a passo de instalação, banco e execução.
- Projeto compila e roda sem erros (testado em 07/12/2026).

**Falta o diagrama entidade-relacionamento (item 7) para fechar tudo que é
código/repositório.** O resto é relatório final e apresentação.
