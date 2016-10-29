package com.infotreco.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.ImageIcon;


public class Principal extends javax.swing.JDialog {

	public Principal() {
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setLayout(new FlowLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("OK");
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Cancel");
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}

        initComponents();
        setTitle("CLINICA ODONTOLÓGICA");

    }

               
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        mnCadastroDentista = new javax.swing.JMenuItem();
        mnCadastroDentista.setSelectedIcon(new ImageIcon("D:\\Java\\Spring Projects\\maven.1477724156257\\Infotreco\\src\\imgs\\dentista12.png"));
        mnCadastroPaciente = new javax.swing.JMenuItem();
        mnCadastroPaciente.setSelectedIcon(new ImageIcon("D:\\Java\\Spring Projects\\maven.1477724156257\\Infotreco\\src\\imgs\\paciente12.png"));
        mnCadastroConsuta = new javax.swing.JMenuItem();
        mnCadastroConsuta.setSelectedIcon(new ImageIcon("D:\\Java\\Spring Projects\\maven.1477724156257\\Infotreco\\src\\imgs\\consulta12.png"));
        mnUsuario = new javax.swing.JMenuItem();
        mnUsuario.setSelectedIcon(new ImageIcon("D:\\Java\\Spring Projects\\maven.1477724156257\\Infotreco\\src\\imgs\\user12.png"));
        jMenu4 = new javax.swing.JMenu();
        mnListarDentista = new javax.swing.JMenuItem();
        mnListarPacientes = new javax.swing.JMenuItem();
        mnListarConsultas = new javax.swing.JMenuItem();
        mnListaUsuario = new javax.swing.JMenuItem();
        jMenu5 = new javax.swing.JMenu();
        mnSair = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/logo.png"))); // NOI18N

        jMenuBar1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jMenu1.setText("Cadastrar");

        mnCadastroDentista.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/dentista12.png"))); // NOI18N
        mnCadastroDentista.setText("Dentista");
        mnCadastroDentista.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnCadastroDentistaActionPerformed(evt);
            }
        });
        jMenu1.add(mnCadastroDentista);

        mnCadastroPaciente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/paciente12.png"))); // NOI18N
        mnCadastroPaciente.setText("Paciente");
        mnCadastroPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnCadastroPacienteActionPerformed(evt);
            }
        });
        jMenu1.add(mnCadastroPaciente);

        mnCadastroConsuta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/consulta12.png"))); // NOI18N
        mnCadastroConsuta.setText("Consulta");
        mnCadastroConsuta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnCadastroConsutaActionPerformed(evt);
            }
        });
        jMenu1.add(mnCadastroConsuta);

        mnUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/user12.png"))); // NOI18N
        mnUsuario.setText("Usuario");
        mnUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnUsuarioActionPerformed(evt);
            }
        });
        jMenu1.add(mnUsuario);

        jMenuBar1.add(jMenu1);

        jMenu4.setText("Listar");

        mnListarDentista.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/List-12.png"))); // NOI18N
        mnListarDentista.setText("Dentistas");
        mnListarDentista.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnListarDentistaActionPerformed(evt);
            }
        });
        jMenu4.add(mnListarDentista);

        mnListarPacientes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/List-12.png"))); // NOI18N
        mnListarPacientes.setText("Pacientes");
        mnListarPacientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnListarPacientesActionPerformed(evt);
            }
        });
        jMenu4.add(mnListarPacientes);

        mnListarConsultas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/List-12.png"))); // NOI18N
        mnListarConsultas.setText("Consultas");
        mnListarConsultas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnListarConsultasActionPerformed(evt);
            }
        });
        jMenu4.add(mnListarConsultas);

        mnListaUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/List-12.png"))); // NOI18N
        mnListaUsuario.setText("Usuarios");
        mnListaUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnListaUsuarioActionPerformed(evt);
            }
        });
        jMenu4.add(mnListaUsuario);

        jMenuBar1.add(jMenu4);

        jMenu5.setText("Sair");

        mnSair.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/sair12.png"))); // NOI18N
        mnSair.setText("Sair do Sistema");
        mnSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnSairActionPerformed(evt);
            }
        });
        jMenu5.add(mnSair);

        jMenuBar1.add(jMenu5);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(0, 10, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 479, Short.MAX_VALUE)
                .addContainerGap())
        );

        setSize(new java.awt.Dimension(918, 547));
        setLocationRelativeTo(null);
    }                   

    private void mnCadastroPacienteActionPerformed(java.awt.event.ActionEvent evt) {                                                   
        FormCadastroPaciente cadPac = new FormCadastroPaciente();
        cadPac.setModal(true);
        cadPac.setVisible(true);
    }                                                  

    private void mnCadastroConsutaActionPerformed(java.awt.event.ActionEvent evt) {                                                  
        FormCadastroConsulta cadCons = new FormCadastroConsulta();
        cadCons.setModal(true);
        cadCons.setVisible(true);
    }                                                 

    private void mnListarPacientesActionPerformed(java.awt.event.ActionEvent evt) {                                                  
        FormListaPaciente lp = new FormListaPaciente();
        lp.setModal(true);
        lp.setVisible(true);
    }                                                 

    private void mnSairActionPerformed(java.awt.event.ActionEvent evt) {                                       
        System.exit(0);
    }                                      

    private void mnListarConsultasActionPerformed(java.awt.event.ActionEvent evt) {                                                  
        FormListaConsultas flc = new FormListaConsultas();
        flc.setModal(true);
        flc.setVisible(true);
    }                                                 

    private void mnCadastroDentistaActionPerformed(java.awt.event.ActionEvent evt) {                                                   
        FormCadastroDentista fcd = new FormCadastroDentista();
        fcd.setModal(true);
        fcd.setVisible(true);
    }                                                  

    private void mnListarDentistaActionPerformed(java.awt.event.ActionEvent evt) {                                                 
        FormListaDentista fld = new FormListaDentista();
        fld.setModal(true);
        fld.setVisible(true);
    }                                                

    private void mnUsuarioActionPerformed(java.awt.event.ActionEvent evt) {                                          
        FormCadastroUsuario fcu = new FormCadastroUsuario();
        fcu.setModal(true);
        fcu.setVisible(true);
    }                                         

    private void mnListaUsuarioActionPerformed(java.awt.event.ActionEvent evt) {                                               
        FormListaUsuario flu = new FormListaUsuario();
        flu.setModal(true);
        flu.setVisible(true);
    }                                              

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Principal().setVisible(true);
            }
        });

    }

    // Variables declaration - do not modify                     
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenu jMenu5;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem mnCadastroConsuta;
    private javax.swing.JMenuItem mnCadastroDentista;
    private javax.swing.JMenuItem mnCadastroPaciente;
    private javax.swing.JMenuItem mnListaUsuario;
    private javax.swing.JMenuItem mnListarConsultas;
    private javax.swing.JMenuItem mnListarDentista;
    private javax.swing.JMenuItem mnListarPacientes;
    private javax.swing.JMenuItem mnSair;
    private javax.swing.JMenuItem mnUsuario;
    // End of variables declaration                   
}


	private final JPanel contentPanel = new JPanel();


	public static void main(String[] args) {
		try {
			Principal dialog = new Principal();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	

}


