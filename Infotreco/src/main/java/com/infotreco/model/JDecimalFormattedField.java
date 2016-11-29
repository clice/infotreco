package com.infotreco.model;

import java.awt.Color;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JTextField;

public class JDecimalFormattedField extends JTextField {

	//////////////////// ATRIBUTOS////////////////////
	// CONSTANTE DEFININDO O FORMATO DE DINHEIRO REAL
	public static final String NUMERO = "#,##0.00; -#,##0.00";
	public static final String REAL = "R$ #,##0.00;R$ -#,##0.00";
	public static final String PORCENTAGEM = "#,##0.00'%';-#,##0.00'%'";

	// FORMATO SENDO USADO
	private DecimalFormat decimalFormat;

	// VALOR INSERIDO NO CAMPO EM DOUBLE
	private double decimalValue = 0.0;

	// VALOR VÁLIDO INICIAL EM STRING
	private String valorString = "0.00";

	// MENSAGEM DE ERRO EXIBIDA QUANDO O NÚMERO DIGITADO FOR INVÁLIDO
	public static final String ERRO = "Valor inválido";

	//////////////////// CONSTRUTORES////////////////////
	// CRIA UM OBJETO QUE TERÁ O FORMATO DEFINIDO
	// SETA O VALOR ANTIDO COM O VALOR NOVO
	// TRANSFORMA DE STRING PARA DOUBLE COM O setValue
	public JDecimalFormattedField(String formato) {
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
	// ATRIBUI O FORMATO DEFINIDO
	// REINICIA AS CONFIGUAÇÕES INICIAIS PARA O FORMATO
	// RETORNA O valorString PARA O VALOR "0.00"
	public void setDecimalFormat(DecimalFormat decimalFormat) {
		this.decimalFormat = decimalFormat;
		setValue("0.00");
		this.thisFocusGained(null);
		setText("0.00");
	}

	// RETORNA O FORMATO SENDO USADO
	public DecimalFormat getDecimalFormat() {
		return decimalFormat;
	}

	//////////////////// GET E SET////////////////////
	//////////////////// valorDouble////////////////////
	// RECEBE A STRING INSERIDA E A TRANSFORMA EM DOUBLE
	private void setValue(String value) {
		try {
			decimalValue = arredondar(Double.parseDouble(value));
		} catch (Exception e) {
			// CASO O VALOR DIGITADO NÃO ESTEJA NO FORMATO DEFINIDO
			value = valorString;
		}
		
		showValue(value);
	}

	public void setValue(Object value) {
		if (value instanceof Double) {
			double d = (Double) value;
			this.setText(String.format("%f", d));
		} else {
			this.setText(value.toString());
		}
	}

	public double getDoubleValue() {
		return decimalValue;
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
			public void focusGained(FocusEvent arg0) {
				thisFocusGained(arg0);

			}

			@Override
			public void focusLost(FocusEvent arg0) {
				thisFocusLost(arg0);
			}
		});
	}

	// VARIFICA SE O VALOR É VÁLIDO
	// SUBSTITUI A VÍRGULA POR PONTO
	// SETA O valorString PARA O NOVO VALOR
	public void thisFocusLost(FocusEvent arg0) {
		String valor = getText().replace(',', '.');
		if (!valor.equals("") && !valor.trim().isEmpty()) {
			valorString = valor;
		}
		setValue(valor);
	}

	// LIMPA O CAMPO PARA QUE SEJA DIGITADO UM NOVO VALOR
	public void thisFocusGained(FocusEvent arg0) {
		super.setText("");
		normalText();
	}

	// MOSTRA O VALOR NO FORMATO DEFINIDO
	public void showValue(String s) {
		try {
			super.setText(decimalFormat.format(new java.math.BigDecimal(s)));
		} catch (Exception e) {
			// CASO O VALOR DIGITADO NÃO ESTEJA NO FORMATO DEFINIDO
			error();
			decimalValue = Double.NaN;
		}
	}

	// MOSTRA A MENSAGEM DE ERRO
	private void error() {
		this.setForeground(Color.red);
		super.setText(ERRO);
	}

	// VOLTA O TEXTO AO FORMATO ORIGINAL
	private void normalText() {
		this.setForeground(null);
	}

	// SETAR O TEXTO INSERIDO
	@Override
	public void setText(String valor) {
		super.setText(valor);
		//this.thisFocusLost(null);
	}

	// ARREDONDAR O VALOR PARA EVITAR ERROS
	public double arredondar(double d) {
		if (d > 0) {
			return (Math.ceil((d * 100.0))) / 100.0;
		} else {
			return (Math.floor((d * 100.0))) / 100.0;
		}
	}

}
