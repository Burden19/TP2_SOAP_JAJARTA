package service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import model.DataSet;
import model.OperationInput;
import model.OperationOutput;
import model.StatResultat;

@WebService(name = "ICalculatrice")
public interface ICalculatrice {

    @WebMethod(operationName = "somme")
    OperationOutput somme(@WebParam(name = "input") OperationInput input);

    @WebMethod(operationName = "soustraction")
    OperationOutput soustraction(@WebParam(name = "input") OperationInput input);

    @WebMethod(operationName = "multiplication")
    OperationOutput multiplication(@WebParam(name = "input") OperationInput input);

    @WebMethod(operationName = "division")
    OperationOutput division(@WebParam(name = "input") OperationInput input) throws ArithmeticException;

    @WebMethod(operationName = "puissance")
    OperationOutput puissance(@WebParam(name = "input") OperationInput input);

    @WebMethod(operationName = "calculerStatistiques")
    StatResultat calculerStatistiques(@WebParam(name = "dataSet") DataSet dataSet) throws Exception;
}
