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

	/**
	 * Cria um novo objeto DecimalFormattedField, com o formato especificado
	 * 
	 * @param formato
	 *            Uma String que será o formato (pattern) do DecimalFormat a ser
	 *            utilizado
	 */
	public JDecimalFormattedField(String formato) {
		super();

		decimalFormat = new DecimalFormat();
		decimalFormat.setRoundingMode(RoundingMode.UP);
		decimalFormat.applyPattern(formato);

		this.setHorizontalAlignment(JTextField.RIGHT);

		setValue(valorString);
		applyActions();
	}

	/** Aplica um novo DecimalFormat */
	public void setDecimalFormat(DecimalFormat decimalFormat) {
		this.decimalFormat = decimalFormat;
		setValue("0.00");
		this.thisFocusGained(null);
		setText("0.00");
	}

	/** Retorna o DecimalFormat sendo usado atualmente */
	public DecimalFormat getDecimalFormat() {
		return decimalFormat;
	}

	/**
	 * Cria as ações de focus para setar e verificar os valores digitados
	 */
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

	/** Verifica se o valor digitado é válido, e insere os novos valores */
	public void thisFocusLost(FocusEvent evt) {
		String valor = getText().replace(',', '.');
		if (!valor.equals("") && !valor.trim().isEmpty()) {
			valorString = valor;
		}
		setValue(valor);
	}

	/** Limpa o campo para que seja digitado novo valor */
	public void thisFocusGained(FocusEvent fe) {
		super.setText("");
		normalText();
	}

	/** Seta os valores no campo */
	private void setValue(String value) {
		try {
			decimalValue = arredondar(Double.parseDouble(value));
		} catch (Exception e) {
			/**
			 * Aqui o valor é inválido, então coloca novamente o valor antigo
			 */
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

	/**
	 * Mostra o valor formatado no padrão do DecimalFormat
	 * 
	 * @param s
	 *            valor informado no campo
	 */
	public void showValue(String s) {
		try {
			super.setText(decimalFormat.format(new java.math.BigDecimal(s)));
		} catch (Exception e) {
			/** Valor inválido, exibe mensagem de erro */
			error();
			decimalValue = Double.NaN;
		}
	}

	/**
	 * Retorna o valor inserido no campo.
	 * 
	 * @return dValue double value
	 */
	public double getDoubleValue() {
		return decimalValue;
	}

	public Object getValue() {
		return getDoubleValue();
	}

	/**
	 * Mostra o texto ERRO em vermelho.
	 */
	private void error() {
		this.setForeground(Color.red);
		super.setText(ERRO);
	}

	/**
	 * Volta o texto ao formato original
	 */
	private void normalText() {
		this.setForeground(null);
	}

	@Override
	public void setText(String valor) {
		super.setText(valor);
		this.thisFocusLost(null);
	}

	/**
	 * Arredondamento para corrigir possíveis diferenças em decimal do valor
	 * exibido com o valor retornado
	 */
	public double arredondar(double d) {
		if (d > 0) {
			return (Math.ceil((d * 100.0))) / 100.0;
		} else {
			return (Math.floor((d * 100.0))) / 100.0;
		}
	}

}
