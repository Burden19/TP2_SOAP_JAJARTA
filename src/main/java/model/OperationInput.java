package model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "operationInput")
@XmlAccessorType(XmlAccessType.FIELD)
public class OperationInput {

    @XmlElement(name = "a")
    private double a;

    @XmlElement(name = "b")
    private double b;

    public OperationInput() {}

    public double getA() { return a; }
    public void setA(double a) { this.a = a; }

    public double getB() { return b; }
    public void setB(double b) { this.b = b; }
}
