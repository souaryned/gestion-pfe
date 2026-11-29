package tn.uma.isamm.gestion_pfe.service;

import tn.uma.isamm.gestion_pfe.dto.PfeForm;

public interface GestionPfe {

	public void deposer(PfeForm form);

    public void confirmerBinome(String matricule);
}