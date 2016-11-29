package com.infotreco.model;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.math.RoundingMode;
import java.text.DecimalFormat;

import javax.swing.JTextField;

public class JMoneyFormattedField extends JTextField {

	//////////////////// ATRIBUTOS////////////////////
	// CONSTANTE DEFININDO O FORMATO DE DINHEIRO REAL
	public static final String REAL = "R$ #,##0.00;R$ -#,##0.00";

	// FORMATO SENDO USADO
	private DecimalFormat decimalFormat;

	// VALOR INSERIDO NO CAMPO EM DOUBLE
	private double valorDouble = 0.0;

	// VALOR VÁLIDO INICIAL EM STRING
	private String valorString = "0.00";

	// MENSAGEM DE ERRO EXIBIDA QUANDO O NÚMERO DIGITADO FOR INVÁLIDO
	public static final String ERRO = "Valor inválido";

	//////////////////// CONSTRUTORES////////////////////
	// CRIA UM OBJETO QUE TERÁ O FORMATO DEFINIDO
	// SETA O VALOR ANTIDO COM O VALOR NOVO
	// TRANSFORMA DE STRING PARA DOUBLE COM O setValue
	public JMoneyFormattedField(String formato) {
		super();

		decimalFormat = new DecimalFormat();
		decimalFormat.setRoundingMode(RoundingMode.UP);
		decimalFormat.applyPattern(formato);

		this.setHorizontalAlignment(JTextField.RIGHT);

		setValue(valorString);
		applyActions();
	}

	//////////////////// MÉTODOS////////////////////
	//////////////////// GET E SET////////////////////
	//////////////////// decimalFormat////////////////////
	// RETORNA O FORMATO SENDO USADO
	public DecimalFormat getDecimalFormat() {
		return decimalFormat;
	}

	// ATRIBUI O FORMATO DEFINIDO
	// REINICIA AS CONFIGUAÇÕES INICIAIS PARA O FORMATO
	// RETORNA O valorString PARA O VALOR "0.00"
	public void setDecimalFormat(DecimalFormat decimalFormat) {
		this.decimalFormat = decimalFormat;
		setValue("0.00");

		this.thisFocusGained(null);
		setText("0.00");
	}

	//////////////////// GET E SET////////////////////
	//////////////////// valorDouble////////////////////
	// RECEBE A STRING INSERIDA E A TRANSFORMA EM DOUBLE
	private void setValue(String valor) {
		try {
			valorDouble = arredondar(Double.parseDouble(valor));
		} catch (Exception e) {
			// CASO O VALOR SEJA INVÁLIDO, RETORNA PARA O INICIAL
			valor = valorString;
		}

		showValue(valor);
	}

	public void setValue(Object valor) {
		if (valor instanceof Double) {
			double d = (Double) valor;
			this.setText(String.format("%f", d));
		} else {
			this.setText(valor.toString());
		}
	}

	// RETORNA O VALOR INSERIDO NO CAMPO
	public double getDoubleValue() {
		return valorDouble;
	}

	public Object getValue() {
		return getDoubleValue();
	}

	//////////////////// OUTROS MÉTODOS////////////////////
	// CRIA AÇÕES PARA VERIFICAR O VALOR QUE FOI INSERIDO
	// LIMPAR O CAMPO DE TEXTO
	private void applyActions() {
		this.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				transferFocus();
			}
		});

		this.addFocusListener(new FocusListener() {

			@Override
			public void focusLost(FocusEvent e) {
				thisFocusLost(e);
			}

			@Override
			public void focusGained(FocusEvent e) {
				thisFocusGained(e);
			}
		});
	}

	// LIMPA O CAMPO PARA QUE SEJA DIGITADO UM NOVO VALOR
	public void thisFocusLost(FocusEvent e) {
		super.setText("");
		this.setForeground(null);
	}

	// VARIFICA SE O VALOR É VÁLIDO
	// SUBSTITUI A VÍRGULA POR PONTO
	// SETA O valorString PARA O NOVO VALOR
	public void thisFocusGained(FocusEvent e) {
		String valor = getText().replace(',', '.');

		if ((!valor.equals("")) && (!valor.trim().isEmpty())) {
			valorString = valor;
		}

		setValue(valor);
	}

	// MOSTRA O VALOR NO FORMATO DEFINIDO
	private void showValue(String valor) {
		try {
			super.setText(decimalFormat.format(new java.math.BigDecimal(valor)));
		} catch (Exception e) {
			// CASO O VALOR DIGITADO NÃO ESTEJA NO FORMATO DEFINIDO
			error();
			valorDouble = Double.NaN;
		}
	}

	// SETAR O TEXTO INSERIDO
	public void setText(String valor) {
		super.setText(valor);
		this.thisFocusLost(null);
	}

	// MOSTRA A MENSAGEM DE ERRO
	private void error() {
		this.setForeground(Color.red);
		super.setText(ERRO);
	}

	// ARREDONDAR O VALOR PARA EVITAR ERROS
	private double arredondar(double valor) {
		if (valor > 0) {
			return (Math.ceil(valor * 100.0) / 100.0);
		} else {
			return (Math.floor(valor * 100.0) / 100.0);
		}
	}

}
