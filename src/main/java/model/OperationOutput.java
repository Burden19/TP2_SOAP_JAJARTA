package model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "operationOutput")
@XmlAccessorType(XmlAccessType.FIELD)
public class OperationOutput {

    @XmlElement(name = "result")
    private double result;

    public OperationOutput() {}

    public double getResult() { return result; }
    public void setResult(double result) { this.result = result; }
}
