package evms.sql.services;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EStructuralFeature;

/**
 * Services Java appeles depuis generate.mtl (invoke) pour le mapping objet -> SQL.
 */
public class SqlServices {

	/** Evenement -> evenement */
	public String tableName(EClass c) {
		return c.getName().toLowerCase();
	}

	/** dateDebut -> date_debut ; reference enseignant -> enseignant_id */
	public String columnName(EStructuralFeature f) {
		String nom = f.getName().replaceAll("([a-z0-9])([A-Z])", "$1_$2").toLowerCase();
		return f instanceof EReference ? nom + "_id" : nom;
	}

	public String sqlType(EAttribute a) {
		String type = a.getEAttributeType().getInstanceClassName();
		if (type == null) {
			return "VARCHAR(255)";
		}
		switch (type) {
		case "int":
		case "java.lang.Integer":
		case "short":
		case "java.lang.Short":
			return "INTEGER";
		case "long":
		case "java.lang.Long":
			return "BIGINT";
		case "double":
		case "java.lang.Double":
		case "float":
		case "java.lang.Float":
			return "DOUBLE PRECISION";
		case "boolean":
		case "java.lang.Boolean":
			return "BOOLEAN";
		case "java.util.Date":
			return "TIMESTAMP";
		default:
			return "VARCHAR(255)";
		}
	}

	/** Valeur SQL d'un attribut ou de la cle etrangere d'une reference. */
	public String sqlValue(EObject o, EStructuralFeature f) {
		Object v = o.eGet(f);
		if (f instanceof EReference) {
			if (!(v instanceof EObject)) {
				return "NULL";
			}
			EObject cible = (EObject) v;
			EStructuralFeature id = cible.eClass().getEStructuralFeature("id");
			return id == null ? "NULL" : String.valueOf(cible.eGet(id));
		}
		if (v == null) {
			return "NULL";
		}
		if (v instanceof Number || v instanceof Boolean) {
			return v.toString().toUpperCase();
		}
		if (v instanceof Date) {
			return "'" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format((Date) v) + "'";
		}
		return "'" + v.toString().replace("'", "''") + "'";
	}
}
