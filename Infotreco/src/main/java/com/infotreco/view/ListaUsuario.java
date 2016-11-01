package com.infotreco.view;

import com.infotreco.model.Usuario;
import com.infotreco.model.UsuarioModel;
import com.infotreco.repository.DAO;
import com.infotreco.repository.UsuarioDAO;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.GroupLayout;
import java.awt.Font;
import javax.swing.UIManager;
import java.awt.Toolkit;
import java.awt.SystemColor;
import javax.swing.JTable;


	public class ListaUsuario  {
		
	    //CHAMANDO A LISTA PACIENTES
	    List<Usuario> usuarios;

	    DefaultTableModel linha;
	    SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

	    /**
	     * Creates new form FormListaUsuario
	     */
	    public ListaUsuario() {
	    	setIconImage(Toolkit.getDefaultToolkit().getImage("D:\\Java\\New\\Infotreco\\Infotreco\\src\\imgs\\user.png"));
	    	getContentPane().setForeground(Color.WHITE);
	        initComponents();
	        setTitle("Lista de Usuarios");
	        
	        
	        DAO<Usuario> dao = new UsuarioDAO();
	        dadosTabelaUsuario(dao.listar());
	    }
	    
	    public void dadosTabelaUsuario(List<Usuario> usuarios){
	    	UsuarioModel um = new UsuarioModel(usuarios);
	    	table.setModel(um);
	    }
                       
	    private void initComponents() {
	        btCadastrarPaciente = new javax.swing.JButton();
	        btSair = new javax.swing.JButton();
	        btExcluirUsuario = new javax.swing.JButton();
	        btAlterarUsuario = new javax.swing.JButton();
	        jPanel2 = new javax.swing.JPanel();
	        new javax.swing.JLabel();
	        jLabel2 = new javax.swing.JLabel();
	        jSeparator1 = new javax.swing.JSeparator();
	        jSeparator1.setForeground(SystemColor.textHighlight);
	        jSeparator1.setBackground(SystemColor.textHighlight);
	        cfPesquisarUsuario = new javax.swing.JFormattedTextField();

	 

	        btCadastrarPaciente.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/cadastrarnovo.png"))); // NOI18N
	        btCadastrarPaciente.setText("Cadastrar Usuario");
	        btCadastrarPaciente.addActionListener(new java.awt.event.ActionListener() {
	            public void actionPerformed(java.awt.event.ActionEvent evt) {
	                btCadastrarPacienteActionPerformed(evt);
	            }
	        });

	        btSair.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/sair.png"))); // NOI18N
	        btSair.setText("Sair");
	        btSair.addActionListener(new java.awt.event.ActionListener() {
	            public void actionPerformed(java.awt.event.ActionEvent evt) {
	                btSairActionPerformed(evt);
	            }
	        });



	        btExcluirUsuario.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/excluir.png"))); // NOI18N
	        btExcluirUsuario.setText("Excluir Usuario");
	        btExcluirUsuario.addActionListener(new java.awt.event.ActionListener() {
	            public void actionPerformed(java.awt.event.ActionEvent evt) {
	                btExcluirUsuarioActionPerformed(evt);
	            }
	        });

	        btAlterarUsuario.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/alteraUsuario.png"))); // NOI18N
	        btAlterarUsuario.setText("Alterar Usuario");
	        btAlterarUsuario.addActionListener(new java.awt.event.ActionListener() {
	            public void actionPerformed(java.awt.event.ActionEvent evt) {
	                btAlterarUsuarioActionPerformed(evt);
	            }
	        });

	        jPanel2.setBackground(new java.awt.Color(255, 255, 255));


	        jLabel2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
	        jLabel2.setForeground(new java.awt.Color(51, 153, 255));
	        jLabel2.setText("LISTA DE USUARIOS");

	        
	        lblNewLabel = new JLabel("");
	        lblNewLabel.setIcon(new ImageIcon("D:\\Java\\New\\Infotreco\\Infotreco\\src\\imgs\\buscar.png"));
	        
	        JLabel iconBusca = new JLabel("");
	        iconBusca.setIcon(new ImageIcon(ListaUsuario.class.getResource("/com/infotreco/img/buscar.png")));
	        
	        table = new JTable();

	        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
	        layout.setHorizontalGroup(
	        	layout.createParallelGroup(Alignment.LEADING)
	        		.addGroup(layout.createSequentialGroup()
	        			.addContainerGap(20, Short.MAX_VALUE)
	        			.addGroup(layout.createParallelGroup(Alignment.TRAILING)
	        				.addGroup(layout.createSequentialGroup()
	        					.addGap(18)
	        					.addComponent(lblNewLabel)
	        					.addPreferredGap(ComponentPlacement.RELATED, 234, Short.MAX_VALUE))
	        				.addGroup(layout.createSequentialGroup()
	        					.addPreferredGap(ComponentPlacement.RELATED)
	        					.addComponent(iconBusca)
	        					.addPreferredGap(ComponentPlacement.RELATED)
	        					.addComponent(cfPesquisarUsuario, GroupLayout.PREFERRED_SIZE, 159, GroupLayout.PREFERRED_SIZE)
	        					.addGap(32)))
	        			.addComponent(btExcluirUsuario, GroupLayout.PREFERRED_SIZE, 140, GroupLayout.PREFERRED_SIZE)
	        			.addGap(18)
	        			.addComponent(btCadastrarPaciente, GroupLayout.PREFERRED_SIZE, 151, GroupLayout.PREFERRED_SIZE)
	        			.addGap(18)
	        			.addComponent(btAlterarUsuario, GroupLayout.PREFERRED_SIZE, 151, GroupLayout.PREFERRED_SIZE)
	        			.addGap(18)
	        			.addComponent(btSair, GroupLayout.PREFERRED_SIZE, 140, GroupLayout.PREFERRED_SIZE)
	        		.addComponent(jPanel2, GroupLayout.DEFAULT_SIZE, 930, Short.MAX_VALUE)
	        		.addComponent(jSeparator1, GroupLayout.DEFAULT_SIZE, 930, Short.MAX_VALUE)
	        		.addGroup(layout.createSequentialGroup()
	        			.addContainerGap()
	        			.addComponent(table, GroupLayout.DEFAULT_SIZE, 910, Short.MAX_VALUE)
	        			.addContainerGap())));
	        layout.setVerticalGroup(
	        	layout.createParallelGroup(Alignment.TRAILING)
	        		.addGroup(layout.createSequentialGroup()
	        			.addComponent(jPanel2, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE)
	        			.addPreferredGap(ComponentPlacement.UNRELATED)
	        			.addComponent(table, GroupLayout.PREFERRED_SIZE, 280, GroupLayout.PREFERRED_SIZE)
	        			.addGap(18)
	        			.addComponent(jSeparator1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
	        			.addPreferredGap(ComponentPlacement.RELATED, 73, Short.MAX_VALUE)
	        			.addGroup(layout.createParallelGroup(Alignment.TRAILING)
	        				.addGroup(layout.createSequentialGroup()
	        					.addComponent(jLabel1_1, GroupLayout.PREFERRED_SIZE, 33, GroupLayout.PREFERRED_SIZE)
	        					.addContainerGap())
	        				.addGroup(layout.createSequentialGroup()
	        					.addGroup(layout.createParallelGroup(Alignment.TRAILING)
	        						.addComponent(lblNewLabel)
	        						.addComponent(iconBusca)
	        						.addGroup(layout.createParallelGroup(Alignment.BASELINE)
	        							.addComponent(btSair)
	        							.addComponent(btAlterarUsuario)
	        							.addComponent(btCadastrarPaciente)
	        							.addComponent(btExcluirUsuario)
	        							.addComponent(cfPesquisarUsuario, GroupLayout.PREFERRED_SIZE, 33, GroupLayout.PREFERRED_SIZE)))
	        					.addGap(39))))
	        );
	        jPanel2.setLayout(null);
	        
	        JLabel lblListaDeUsurios = new JLabel("LISTA DE USUÁRIOS");
	        lblListaDeUsurios.setBounds(10, 62, 184, 22);
	        jPanel2.add(lblListaDeUsurios);
	        lblListaDeUsurios.setForeground(UIManager.getColor("MenuItem.selectionBackground"));
	        lblListaDeUsurios.setFont(new Font("Tahoma", Font.BOLD, 18));
	        jPanel3 = new javax.swing.JPanel();
	        jPanel3.setBounds(0, 85, 930, 10);
	        jPanel2.add(jPanel3);
	        
	        
	        	        jPanel3.setBackground(new java.awt.Color(0, 153, 255));
	        	        
	        	        	        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
	        	        	        jPanel3.setLayout(jPanel3Layout);
	        	        	        jPanel3Layout.setHorizontalGroup(
	        	        	            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
	        	        	            .addGap(0, 900, Short.MAX_VALUE)
	        	        	        );
	        	        	        jPanel3Layout.setVerticalGroup(
	        	        	            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
	        	        	            .addGap(0, 10, Short.MAX_VALUE)
	        	        	        );
	        getContentPane().setLayout(layout);

	        pack();
	        setLocationRelativeTo(null);
	    }// </editor-fold>                        

	    private void btCadastrarPacienteActionPerformed(java.awt.event.ActionEvent evt) {                                                    
	        CadastroUsuario c = new CadastroUsuario();
	        c.setVisible(true);
	        preencherTabela();
	    }                                                   

	    private void btSairActionPerformed(java.awt.event.ActionEvent evt) {                                       
	        dispose();
	    }                                      

	    private void btExcluirUsuarioActionPerformed(java.awt.event.ActionEvent evt) {                                                 
	      /*  try {
	            if (Usuario.getSelectedRow() < 0) {
	                JOptionPane.showMessageDialog(rootPane, "Selecione uma linha");
	            } else {
	                UsuarioDAO usuarioDAO = new UsuarioDAO();

	                if (JOptionPane.showConfirmDialog(rootPane, "Deseja excluir o paciente?") == 0) {
	                   /* usuarioDAO.remove((Long) Usuarios.getValueAt(tbUsuarios.getSelectedRow(), 0));
	                    JOptionPane.showMessageDialog(rootPane, "Registro excluído");
	                }
	            }
	        } catch (Exception e) {
	            JOptionPane.showMessageDialog(rootPane, "Erro na exclusão do registro");
	        }*/
	    }                                                

	    private void btAlterarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {                                                 
	    /*    if (tbUsuarios.getSelectedRow() < 0) {
	            JOptionPane.showMessageDialog(rootPane, "Selecione uma linha");
	        } else {
	            CadastroUsuario c = new CadastroUsuario();
	            c.estado = "alterar";
	            c.usuario.setIdUsuario((Long) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 0));
	            c.usuario.setNomeUsuario((String) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 1));
	            try {
	                fcu.usuario.setDataNascimentoUsuario(df.parse((String) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 2)));
	            } catch (ParseException ex) {
	                Logger.getLogger(ListaPaciente.class.getName()).log(Level.SEVERE, null, ex);
	            }
	            c.usuario.setEnderecoUsuario((String) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 3));
	            c.usuario.setTelUsuario((String) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 4));
	            c.usuario.setUfUsuario((String) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 5));
	            c.usuario.setCidadeUsuario((String) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 6));
	            c.usuario.setBairroUsuario((String) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 7));
	            c.usuario.setCepUsuario((String) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 8));
	            c.usuario.setCpfUsuario((String) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 9));
	            c.usuario.setSexoUsuario((String) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 10));
	            //fcu.usuario.setLoginUsuario((String) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 11));
	            //fcu.usuario.setSenhaUsuario((String) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 12));
	            //fcu.usuario.setConfirmaSenhaUsuario((String) tbUsuarios.getValueAt(tbUsuarios.getSelectedRow(), 13));

	            fcu.setTitle("Alteração de Dados do Usuario");
	            fcu.setModal(true);
	            fcu.setVisible(true);
	        }*/
	    }                                                                                         

	    
	    ////////////////////METODO PARA BUSCAR USUARIO////////////////////
	   /* private void buscarPaciente() {
/*	        UsuarioDAO usuarioDAO = new UsuarioDAO();

	        //BUSCAR PELO NOME
	        if (!cfPesquisarUsuario.getText().isEmpty()) {
	            usuarios = usuarioDAO.BuscaNomeUsuario(cfPesquisarUsuario.getText());
	        } else {
	            usuarios = usuarioDAO.listaUsuario();
	        }

	        preencherTabela();*/
	    ////////////////////METODO PARA PREENCHER A TABELA USUARIO////////////////////
	    private void preencherTabela() {
	    /*    Usuarios.setModel(new DefaultTableModel(
	                new Object[][]{}, new String[]{"Código", "Nome do Usuario", "Data de Nascimento", "Endereço", "Telefone",
	                    "UF", "Cidade", "Bairro", "CEP", "CPF", "Sexo"}));

	        linha = (DefaultTableModel) tbUsuarios.getModel();

	        TableRowSorter<TableModel> sorter;
	        sorter = new TableRowSorter<>(tbUsuarios.getModel());
	        tbUsuarios.setRowSorter(sorter);

	        try {
	            for (Usuario usuario : usuarios) {
	                linha.addRow(new Object[]{
	                    usuario.getIdUsuario(),
	                    usuario.getNomeUsuario(),
	                    df.format(usuario.getDataNascimentoUsuario()),
	                    usuario.getEnderecoUsuario(),
	                    usuario.getTelUsuario(),
	                    usuario.getUfUsuario(),
	                    usuario.getCidadeUsuario(),
	                    usuario.getBairroUsuario(),
	                    usuario.getCepUsuario(),
	                    usuario.getCpfUsuario(),
	                    usuario.getSexoUsuario()
	                });
	            }
	        } catch (Exception e) {
	            JOptionPane.showMessageDialog(rootPane, "Erro na montagem da tabela");
	        }*/
	    }

	    /**
	     * @param args the command line arguments
	     */
	    public static void main(String args[]) {
	     /*   try {
	            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
	                if ("Nimbus".equals(info.getName())) {
	                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
	                    break;
	                }
	            }
	        } catch (ClassNotFoundException ex) {
	            java.util.logging.Logger.getLogger(ListaUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
	        } catch (InstantiationException ex) {
	            java.util.logging.Logger.getLogger(ListaUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
	        } catch (IllegalAccessException ex) {
	            java.util.logging.Logger.getLogger(ListaUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
	        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
	            java.util.logging.Logger.getLogger(ListaUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
	        }

	        java.awt.EventQueue.invokeLater(new Runnable() {
	            public void run() {
	                new ListaUsuario().setVisible(true);
	            }
	        });*/
	    }
                   
	    private javax.swing.JButton btAlterarUsuario;
	    private javax.swing.JButton btCadastrarPaciente;
	    private javax.swing.JButton btExcluirUsuario;
	    private javax.swing.JButton btSair;
	    private javax.swing.JFormattedTextField cfPesquisarUsuario;
	    private JLabel jLabel1_1;
	    private javax.swing.JLabel jLabel2;
	    private javax.swing.JPanel jPanel2;
	    private javax.swing.JPanel jPanel3;
	    private javax.swing.JSeparator jSeparator1;
	    private JLabel lblNewLabel;
	    private JTable table;
	}
