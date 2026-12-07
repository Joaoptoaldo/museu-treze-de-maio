package com.example.firstapp.controller;

import java.io.File;
import java.sql.SQLException;
import java.time.LocalDate;

import com.example.firstapp.dao.CategoriaDAO;
import com.example.firstapp.dao.Dao;
import com.example.firstapp.dao.NoticiaDAO;
import com.example.firstapp.model.Categoria;
import com.example.firstapp.model.Noticia;
import com.example.firstapp.model.Usuario;
import com.example.firstapp.util.Sessao;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;

public class NoticiaController {

    @FXML private TextField txtId;
    @FXML private TextField txtTitulo;
    @FXML private TextField txtResumo;
    @FXML private TextArea txtTexto;
    @FXML private TextField txtImagem;
    @FXML private ComboBox<Categoria> cbCategoria;
    @FXML private ComboBox<String> cbSituacao;   // RASCUNHO / PUBLICADA / ARQUIVADA
    @FXML private DatePicker dpData;
    @FXML private CheckBox chkDestaque;

    @FXML private TableView<Noticia> table;
    @FXML private TableColumn<Noticia, Number> colId;
    @FXML private TableColumn<Noticia, String> colTitulo;
    @FXML private TableColumn<Noticia, String> colCategoria;
    @FXML private TableColumn<Noticia, String> colAutor;
    @FXML private TableColumn<Noticia, String> colSituacao;
    @FXML private TableColumn<Noticia, String> colData;
    @FXML private TableColumn<Noticia, String> colDestaque;

    private final NoticiaDAO noticiaDAO = new NoticiaDAO();
    private final Dao<Noticia> dao = noticiaDAO;
    private final CategoriaDAO categoriaDAO = new CategoriaDAO();
    private final ObservableList<Noticia> dados = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Combos
        cbSituacao.setItems(FXCollections.observableArrayList("RASCUNHO", "PUBLICADA", "ARQUIVADA"));
        try {
            cbCategoria.setItems(FXCollections.observableArrayList(categoriaDAO.listar()));
        } catch (SQLException e) {
            showError("Banco de dados", e.getMessage());
        }

        // Tabela
        colId.setCellValueFactory(c -> new javafx.beans.property.SimpleIntegerProperty(c.getValue().getId()));
        colTitulo.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getTitulo()));
        colCategoria.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getCategoriaNome()));
        colAutor.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getAutorNome()));
        colSituacao.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getSituacao()));
        colData.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(
                c.getValue().getDataPublicacao() == null ? "" : FeedController.formatar(c.getValue().getDataPublicacao())));
        colDestaque.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().isDestaque() ? "★" : ""));

        table.setItems(dados);
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> preencherFormulario(sel));

        recarregarTabela();
        onNovo();
    }

    private void preencherFormulario(Noticia n) {
        if (n == null) {
            txtId.clear(); txtTitulo.clear(); txtResumo.clear(); txtTexto.clear(); txtImagem.clear();
            cbCategoria.setValue(null);
            cbSituacao.setValue("RASCUNHO");
            dpData.setValue(null);
            chkDestaque.setSelected(false);
            return;
        }
        txtId.setText(String.valueOf(n.getId()));
        txtTitulo.setText(n.getTitulo());
        txtResumo.setText(n.getResumo());
        txtTexto.setText(n.getTexto());
        txtImagem.setText(n.getImagemCapa());
        cbCategoria.setValue(null);
        for (Categoria c : cbCategoria.getItems()) {
            if (c.getId().equals(n.getCategoriaId())) cbCategoria.setValue(c);
        }
        cbSituacao.setValue(n.getSituacao());
        dpData.setValue(n.getDataPublicacao());
        chkDestaque.setSelected(n.isDestaque());
    }

    @FXML
    private void onEscolherImagem() {
        FileChooser fc = new FileChooser();
        fc.setTitle("Escolher imagem de capa");
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Imagens", "*.png", "*.jpg", "*.jpeg", "*.gif"));
        File arquivo = fc.showOpenDialog(txtImagem.getScene().getWindow());
        if (arquivo != null) txtImagem.setText(arquivo.getAbsolutePath());
    }

    @FXML
    private void onNovo() {
        table.getSelectionModel().clearSelection();
        preencherFormulario(null);
    }

    @FXML
    private void onSalvar() {
        Usuario usuario = obterUsuarioComPermissao();
        if (usuario == null) return;

        try {
            String titulo = txtTitulo.getText() == null ? "" : txtTitulo.getText().trim();
            String resumo = txtResumo.getText() == null ? "" : txtResumo.getText().trim();
            String texto = txtTexto.getText() == null ? "" : txtTexto.getText().trim();
            String imagem = txtImagem.getText() == null ? "" : txtImagem.getText().trim();

            Categoria categoria = cbCategoria.getValue();
            String situacao = cbSituacao.getValue();

            validar(titulo, resumo, texto, categoria, situacao, chkDestaque.isSelected());

            if (situacao.equals("PUBLICADA") && dpData.getValue() == null) {
                dpData.setValue(LocalDate.now());
            }

            Noticia n = new Noticia();

            String idStr = txtId.getText();
            n.setId((idStr == null || idStr.trim().isEmpty())
                    ? null
                    : Integer.parseInt(idStr));

            n.setTitulo(titulo);
            n.setResumo(resumo);
            n.setTexto(texto);
            n.setImagemCapa(imagem.isEmpty() ? null : imagem);
            n.setCategoriaId(categoria.getId());
            n.setAutorId(usuario.getId());
            n.setDataPublicacao(dpData.getValue());
            n.setSituacao(situacao);
            n.setDestaque(chkDestaque.isSelected());

            if (n.getId() == null) {
                dao.inserir(n);

            } else if (ehAdministrador(usuario)) {
                dao.atualizar(n);

            } else if (!noticiaDAO.atualizarDoAutor(n, usuario.getId())) {
                showError(
                        "Acesso negado",
                        "A notícia não existe ou não pertence a você."
                );
                return;
            }

            recarregarTabela();
            onNovo();

            showInfo("Sucesso", "Notícia salva com sucesso.");

        } catch (IllegalArgumentException e) {
            showError("Validação", e.getMessage());

        } catch (SQLException e) {
            showError("Banco de dados", e.getMessage());
        }
    }

    @FXML
    private void onExcluir() {
        Usuario usuario = obterUsuarioComPermissao();
        if (usuario == null) return;

        try {
            if (txtId.getText() == null || txtId.getText().trim().isEmpty()) {
                showError("Atenção", "Selecione uma notícia para excluir.");
                return;
            }

            int id = Integer.parseInt(txtId.getText());

            Alert confirm = new Alert(
                    Alert.AlertType.CONFIRMATION,
                    "Excluir a notícia selecionada?",
                    ButtonType.YES,
                    ButtonType.NO
            );

            confirm.setHeaderText("Confirmação");
            confirm.showAndWait();

            if (confirm.getResult() == ButtonType.YES) {
                boolean excluida = true;

                if (ehAdministrador(usuario)) {
                    dao.excluir(id);
                } else {
                    excluida = noticiaDAO.excluirDoAutor(id, usuario.getId());
                }

                if (!excluida) {
                    showError(
                            "Acesso negado",
                            "A notícia não existe ou não pertence a você."
                    );
                    return;
                }

                recarregarTabela();
                onNovo();
            }

        } catch (SQLException e) {
            showError("Banco de dados", e.getMessage());
        }
    }

    private boolean ehAdministrador(Usuario usuario) {
        return usuario != null && "ADMIN".equals(usuario.getPerfil());
    }

    private boolean podeGerenciarNoticias(Usuario usuario) {
        return usuario != null
                && ("ADMIN".equals(usuario.getPerfil())
                || "EDITOR".equals(usuario.getPerfil()));
    }

    private Usuario obterUsuarioComPermissao() {
        Usuario usuario = Sessao.getUsuarioLogado();

        if (usuario == null || usuario.getId() == null
                || !podeGerenciarNoticias(usuario)) {
            showError(
                    "Acesso negado",
                    "Somente administradores e editores podem gerenciar notícias."
            );
            return null;
        }

        return usuario;
    }

    private void recarregarTabela() {
        Usuario usuario = Sessao.getUsuarioLogado();

        if (usuario == null || usuario.getId() == null
                || !podeGerenciarNoticias(usuario)) {
            dados.clear();

            showError(
                    "Acesso negado",
                    "Somente administradores e editores podem visualizar as notícias."
            );

            return;
        }

        try {
            if (ehAdministrador(usuario)) {
                dados.setAll(dao.listar());
            } else {
                dados.setAll(noticiaDAO.listarPorAutor(usuario.getId()));
            }

        } catch (SQLException e) {
            showError("Banco de dados", e.getMessage());
        }
    }

    private void validar(String titulo, String resumo, String texto, Categoria categoria,
                         String situacao, boolean destaque) {
        if (titulo.isEmpty()) throw new IllegalArgumentException("Título é obrigatório.");
        if (titulo.length() > 150) throw new IllegalArgumentException("Título deve ter no máximo 150 caracteres.");
        if (resumo.isEmpty()) throw new IllegalArgumentException("Resumo é obrigatório.");
        if (resumo.length() > 255) throw new IllegalArgumentException("Resumo deve ter no máximo 255 caracteres.");
        if (texto.isEmpty()) throw new IllegalArgumentException("Texto é obrigatório.");
        if (categoria == null) throw new IllegalArgumentException("Categoria é obrigatória.");
        if (situacao == null) throw new IllegalArgumentException("Situação é obrigatória.");
        // RN08: somente notícias publicadas podem ser destaque
        if (destaque && !"PUBLICADA".equals(situacao))
            throw new IllegalArgumentException("Somente notícias publicadas podem ser marcadas como destaque.");
    }

    private void showError(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle(title);
        a.setHeaderText(title);
        a.setContentText(msg);
        a.showAndWait();
    }

    private void showInfo(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(title);
        a.setContentText(msg);
        a.showAndWait();
    }
}
