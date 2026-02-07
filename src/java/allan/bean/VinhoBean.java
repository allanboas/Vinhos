/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package allan.bean;

import allan.entity.Vinho;
import java.util.ArrayList;
import java.util.List;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

/**
 *
 * @author analia
 */
@ManagedBean
@SessionScoped
public class VinhoBean {
    private Vinho vinho = new Vinho();
    private List<Vinho> vinhos = new ArrayList<>();

    public void adicionar(){
        vinhos.add(vinho);
        vinho = new Vinho();
    }
    
    public Vinho getVinho() {
        return vinho;
    }

    public void setVinho(Vinho vinho) {
        this.vinho = vinho;
    }

    public List<Vinho> getVinhos() {
        return vinhos;
    }

    public void setVinhos(List<Vinho> vinhos) {
        this.vinhos = vinhos;
    }
}
