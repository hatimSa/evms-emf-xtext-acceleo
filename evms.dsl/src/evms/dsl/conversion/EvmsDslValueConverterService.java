package evms.dsl.conversion;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.eclipse.xtext.common.services.DefaultTerminalConverters;
import org.eclipse.xtext.conversion.IValueConverter;
import org.eclipse.xtext.conversion.ValueConverter;
import org.eclipse.xtext.conversion.ValueConverterException;
import org.eclipse.xtext.nodemodel.INode;

/**
 * Convertit les regles DATE ("aaaa-mm-jj hh:mm") et REF_ID du DSL.
 */
public class EvmsDslValueConverterService extends DefaultTerminalConverters {

	public static final String FORMAT = "yyyy-MM-dd HH:mm";

	@ValueConverter(rule = "REF_ID")
	public IValueConverter<String> REF_ID() {
		return new IValueConverter<String>() {
			@Override
			public String toValue(String string, INode node) {
				return string == null ? null : string.trim();
			}

			@Override
			public String toString(String value) {
				return value;
			}
		};
	}

	@ValueConverter(rule = "DATE")
	public IValueConverter<Date> DATE() {
		return new IValueConverter<Date>() {
			@Override
			public Date toValue(String string, INode node) throws ValueConverterException {
				String texte = STRING().toValue(string, node);
				if (texte == null || texte.isEmpty()) {
					return null;
				}
				try {
					SimpleDateFormat format = new SimpleDateFormat(FORMAT);
					format.setLenient(false);
					return format.parse(texte);
				} catch (ParseException e) {
					throw new ValueConverterException("Date invalide '" + texte + "', format attendu : " + FORMAT, node, e);
				}
			}

			@Override
			public String toString(Date value) {
				return STRING().toString(new SimpleDateFormat(FORMAT).format(value));
			}
		};
	}
}
