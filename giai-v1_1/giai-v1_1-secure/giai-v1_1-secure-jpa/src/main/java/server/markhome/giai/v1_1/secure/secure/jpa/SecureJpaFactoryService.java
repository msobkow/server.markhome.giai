// Description: Java 25 JPA implementation of a Secure factory service.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.secure.secure.jpa;

import java.io.Serializable;
import java.math.*;
import java.net.InetAddress;
import java.time.*;	
import java.util.*;
import jakarta.persistence.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secure.*;

/**
 *	JPA Factory Services for schema Secure as specified by ISecureFactory.
 */
@Service("secure11JpaFactoryService")
public class SecureJpaFactoryService
	implements ISecureFactory
{

	@Autowired
	@Qualifier("secure11JpaClusterFactoryService")
	protected SecureJpaClusterFactoryService clusterFactoryService;

	@Autowired
	@Qualifier("secure11JpaTenantFactoryService")
	protected SecureJpaTenantFactoryService tenantFactoryService;

	@Autowired
	@Qualifier("secure11JpaTableInfoFactoryService")
	protected SecureJpaTableInfoFactoryService tableinfoFactoryService;

	@Autowired
	@Qualifier("secure11JpaISOCcyFactoryService")
	protected SecureJpaISOCcyFactoryService isoccyFactoryService;

	@Autowired
	@Qualifier("secure11JpaISOCtryFactoryService")
	protected SecureJpaISOCtryFactoryService isoctryFactoryService;

	@Autowired
	@Qualifier("secure11JpaISOCtryCcyFactoryService")
	protected SecureJpaISOCtryCcyFactoryService isoctryccyFactoryService;

	@Autowired
	@Qualifier("secure11JpaISOCtryLangFactoryService")
	protected SecureJpaISOCtryLangFactoryService isoctrylangFactoryService;

	@Autowired
	@Qualifier("secure11JpaISOLangFactoryService")
	protected SecureJpaISOLangFactoryService isolangFactoryService;

	@Autowired
	@Qualifier("secure11JpaISOTZoneFactoryService")
	protected SecureJpaISOTZoneFactoryService isotzoneFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecUserFactoryService")
	protected SecureJpaSecUserFactoryService secuserFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecUserPasswordFactoryService")
	protected SecureJpaSecUserPasswordFactoryService secuserpasswordFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecUserEMConfFactoryService")
	protected SecureJpaSecUserEMConfFactoryService secuseremconfFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecUserPWResetFactoryService")
	protected SecureJpaSecUserPWResetFactoryService secuserpwresetFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecUserPWHistoryFactoryService")
	protected SecureJpaSecUserPWHistoryFactoryService secuserpwhistoryFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecSysGrpFactoryService")
	protected SecureJpaSecSysGrpFactoryService secsysgrpFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecSysGrpIncFactoryService")
	protected SecureJpaSecSysGrpIncFactoryService secsysgrpincFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecSysGrpMembFactoryService")
	protected SecureJpaSecSysGrpMembFactoryService secsysgrpmembFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecClusGrpFactoryService")
	protected SecureJpaSecClusGrpFactoryService secclusgrpFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecClusGrpMembFactoryService")
	protected SecureJpaSecClusGrpMembFactoryService secclusgrpmembFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecTentGrpFactoryService")
	protected SecureJpaSecTentGrpFactoryService sectentgrpFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecTentGrpMembFactoryService")
	protected SecureJpaSecTentGrpMembFactoryService sectentgrpmembFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecSysRoleFactoryService")
	protected SecureJpaSecSysRoleFactoryService secsysroleFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecSysRoleEnablesFactoryService")
	protected SecureJpaSecSysRoleEnablesFactoryService secsysroleenablesFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecSysRoleMembFactoryService")
	protected SecureJpaSecSysRoleMembFactoryService secsysrolemembFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecClusRoleFactoryService")
	protected SecureJpaSecClusRoleFactoryService secclusroleFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecClusRoleMembFactoryService")
	protected SecureJpaSecClusRoleMembFactoryService secclusrolemembFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecTentRoleFactoryService")
	protected SecureJpaSecTentRoleFactoryService sectentroleFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecTentRoleMembFactoryService")
	protected SecureJpaSecTentRoleMembFactoryService sectentrolemembFactoryService;

	@Autowired
	@Qualifier("secure11JpaSecSessionFactoryService")
	protected SecureJpaSecSessionFactoryService secsessionFactoryService;

	@Autowired
	@Qualifier("secure11JpaSysClusterFactoryService")
	protected SecureJpaSysClusterFactoryService sysclusterFactoryService;


	public SecureJpaFactoryService() { }

	@Override
	public ISecureClusterFactory getFactoryCluster() {
		return(clusterFactoryService);
	}

	public SecureJpaClusterFactoryService getClusterFactoryService() {
		return(clusterFactoryService);
	}

	@Override
	public ISecureTenantFactory getFactoryTenant() {
		return(tenantFactoryService);
	}

	public SecureJpaTenantFactoryService getTenantFactoryService() {
		return(tenantFactoryService);
	}

	@Override
	public ISecureTableInfoFactory getFactoryTableInfo() {
		return(tableinfoFactoryService);
	}

	public SecureJpaTableInfoFactoryService getTableInfoFactoryService() {
		return(tableinfoFactoryService);
	}

	@Override
	public ISecureISOCcyFactory getFactoryISOCcy() {
		return(isoccyFactoryService);
	}

	public SecureJpaISOCcyFactoryService getISOCcyFactoryService() {
		return(isoccyFactoryService);
	}

	@Override
	public ISecureISOCtryFactory getFactoryISOCtry() {
		return(isoctryFactoryService);
	}

	public SecureJpaISOCtryFactoryService getISOCtryFactoryService() {
		return(isoctryFactoryService);
	}

	@Override
	public ISecureISOCtryCcyFactory getFactoryISOCtryCcy() {
		return(isoctryccyFactoryService);
	}

	public SecureJpaISOCtryCcyFactoryService getISOCtryCcyFactoryService() {
		return(isoctryccyFactoryService);
	}

	@Override
	public ISecureISOCtryLangFactory getFactoryISOCtryLang() {
		return(isoctrylangFactoryService);
	}

	public SecureJpaISOCtryLangFactoryService getISOCtryLangFactoryService() {
		return(isoctrylangFactoryService);
	}

	@Override
	public ISecureISOLangFactory getFactoryISOLang() {
		return(isolangFactoryService);
	}

	public SecureJpaISOLangFactoryService getISOLangFactoryService() {
		return(isolangFactoryService);
	}

	@Override
	public ISecureISOTZoneFactory getFactoryISOTZone() {
		return(isotzoneFactoryService);
	}

	public SecureJpaISOTZoneFactoryService getISOTZoneFactoryService() {
		return(isotzoneFactoryService);
	}

	@Override
	public ISecureSecUserFactory getFactorySecUser() {
		return(secuserFactoryService);
	}

	public SecureJpaSecUserFactoryService getSecUserFactoryService() {
		return(secuserFactoryService);
	}

	@Override
	public ISecureSecUserPasswordFactory getFactorySecUserPassword() {
		return(secuserpasswordFactoryService);
	}

	public SecureJpaSecUserPasswordFactoryService getSecUserPasswordFactoryService() {
		return(secuserpasswordFactoryService);
	}

	@Override
	public ISecureSecUserEMConfFactory getFactorySecUserEMConf() {
		return(secuseremconfFactoryService);
	}

	public SecureJpaSecUserEMConfFactoryService getSecUserEMConfFactoryService() {
		return(secuseremconfFactoryService);
	}

	@Override
	public ISecureSecUserPWResetFactory getFactorySecUserPWReset() {
		return(secuserpwresetFactoryService);
	}

	public SecureJpaSecUserPWResetFactoryService getSecUserPWResetFactoryService() {
		return(secuserpwresetFactoryService);
	}

	@Override
	public ISecureSecUserPWHistoryFactory getFactorySecUserPWHistory() {
		return(secuserpwhistoryFactoryService);
	}

	public SecureJpaSecUserPWHistoryFactoryService getSecUserPWHistoryFactoryService() {
		return(secuserpwhistoryFactoryService);
	}

	@Override
	public ISecureSecSysGrpFactory getFactorySecSysGrp() {
		return(secsysgrpFactoryService);
	}

	public SecureJpaSecSysGrpFactoryService getSecSysGrpFactoryService() {
		return(secsysgrpFactoryService);
	}

	@Override
	public ISecureSecSysGrpIncFactory getFactorySecSysGrpInc() {
		return(secsysgrpincFactoryService);
	}

	public SecureJpaSecSysGrpIncFactoryService getSecSysGrpIncFactoryService() {
		return(secsysgrpincFactoryService);
	}

	@Override
	public ISecureSecSysGrpMembFactory getFactorySecSysGrpMemb() {
		return(secsysgrpmembFactoryService);
	}

	public SecureJpaSecSysGrpMembFactoryService getSecSysGrpMembFactoryService() {
		return(secsysgrpmembFactoryService);
	}

	@Override
	public ISecureSecClusGrpFactory getFactorySecClusGrp() {
		return(secclusgrpFactoryService);
	}

	public SecureJpaSecClusGrpFactoryService getSecClusGrpFactoryService() {
		return(secclusgrpFactoryService);
	}

	@Override
	public ISecureSecClusGrpMembFactory getFactorySecClusGrpMemb() {
		return(secclusgrpmembFactoryService);
	}

	public SecureJpaSecClusGrpMembFactoryService getSecClusGrpMembFactoryService() {
		return(secclusgrpmembFactoryService);
	}

	@Override
	public ISecureSecTentGrpFactory getFactorySecTentGrp() {
		return(sectentgrpFactoryService);
	}

	public SecureJpaSecTentGrpFactoryService getSecTentGrpFactoryService() {
		return(sectentgrpFactoryService);
	}

	@Override
	public ISecureSecTentGrpMembFactory getFactorySecTentGrpMemb() {
		return(sectentgrpmembFactoryService);
	}

	public SecureJpaSecTentGrpMembFactoryService getSecTentGrpMembFactoryService() {
		return(sectentgrpmembFactoryService);
	}

	@Override
	public ISecureSecSysRoleFactory getFactorySecSysRole() {
		return(secsysroleFactoryService);
	}

	public SecureJpaSecSysRoleFactoryService getSecSysRoleFactoryService() {
		return(secsysroleFactoryService);
	}

	@Override
	public ISecureSecSysRoleEnablesFactory getFactorySecSysRoleEnables() {
		return(secsysroleenablesFactoryService);
	}

	public SecureJpaSecSysRoleEnablesFactoryService getSecSysRoleEnablesFactoryService() {
		return(secsysroleenablesFactoryService);
	}

	@Override
	public ISecureSecSysRoleMembFactory getFactorySecSysRoleMemb() {
		return(secsysrolemembFactoryService);
	}

	public SecureJpaSecSysRoleMembFactoryService getSecSysRoleMembFactoryService() {
		return(secsysrolemembFactoryService);
	}

	@Override
	public ISecureSecClusRoleFactory getFactorySecClusRole() {
		return(secclusroleFactoryService);
	}

	public SecureJpaSecClusRoleFactoryService getSecClusRoleFactoryService() {
		return(secclusroleFactoryService);
	}

	@Override
	public ISecureSecClusRoleMembFactory getFactorySecClusRoleMemb() {
		return(secclusrolemembFactoryService);
	}

	public SecureJpaSecClusRoleMembFactoryService getSecClusRoleMembFactoryService() {
		return(secclusrolemembFactoryService);
	}

	@Override
	public ISecureSecTentRoleFactory getFactorySecTentRole() {
		return(sectentroleFactoryService);
	}

	public SecureJpaSecTentRoleFactoryService getSecTentRoleFactoryService() {
		return(sectentroleFactoryService);
	}

	@Override
	public ISecureSecTentRoleMembFactory getFactorySecTentRoleMemb() {
		return(sectentrolemembFactoryService);
	}

	public SecureJpaSecTentRoleMembFactoryService getSecTentRoleMembFactoryService() {
		return(sectentrolemembFactoryService);
	}

	@Override
	public ISecureSecSessionFactory getFactorySecSession() {
		return(secsessionFactoryService);
	}

	public SecureJpaSecSessionFactoryService getSecSessionFactoryService() {
		return(secsessionFactoryService);
	}

	@Override
	public ISecureSysClusterFactory getFactorySysCluster() {
		return(sysclusterFactoryService);
	}

	public SecureJpaSysClusterFactoryService getSysClusterFactoryService() {
		return(sysclusterFactoryService);
	}

}
