package metier;

import jakarta.jws.WebService;
import model.DataSet;
import model.OperationInput;
import model.OperationOutput;
import model.StatResultat;
import service.*;

import java.util.Collections;
import java.util.List;

@WebService(
        endpointInterface = "service.ICalculatrice",
        serviceName = "CalculatriceService",
        portName = "CalculatricePort"
)
public class Calculatrice implements ICalculatrice {

    @Override
    public OperationOutput somme(OperationInput input) {
        OperationOutput output = new OperationOutput();
        output.setResult(input.getA() + input.getB());
        return output;
    }

    @Override
    public OperationOutput soustraction(OperationInput input) {
        OperationOutput output = new OperationOutput();
        output.setResult(input.getA() - input.getB());
        return output;
    }

    @Override
    public OperationOutput multiplication(OperationInput input) {
        OperationOutput output = new OperationOutput();
        output.setResult(input.getA() * input.getB());
        return output;
    }

    @Override
    public OperationOutput division(OperationInput input) throws ArithmeticException {
        if (input.getB() == 0) {
            throw new ArithmeticException("La division par zéro n'est pas autorisée.");
        }
        OperationOutput output = new OperationOutput();
        output.setResult(input.getA() / input.getB());
        return output;
    }

    @Override
    public OperationOutput puissance(OperationInput input) {
        OperationOutput output = new OperationOutput();
        output.setResult(Math.pow(input.getA(), input.getB()));
        return output;
    }

    @Override
    public StatResultat calculerStatistiques(DataSet dataSet) throws Exception {
        if (dataSet == null || dataSet.getNombres() == null || dataSet.getNombres().isEmpty()) {
            throw new Exception("La liste de nombres ne peut pas être nulle ou vide.");
        }

        List<Double> nombres = dataSet.getNombres();

        double somme = nombres.stream().mapToDouble(Double::doubleValue).sum();
        double moyenne = somme / nombres.size();
        double min = Collections.min(nombres);
        double max = Collections.max(nombres);

        StatResultat resultat = new StatResultat();
        resultat.setSomme(somme);
        resultat.setMoyenne(moyenne);
        resultat.setMin(min);
        resultat.setMax(max);

        return resultat;
    }
}
