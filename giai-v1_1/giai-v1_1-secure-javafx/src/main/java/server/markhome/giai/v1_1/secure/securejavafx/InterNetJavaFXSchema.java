// Description: Java 25 JavaFX Schema for InterNet.

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
 *	
 */

package server.markhome.giai.v1_1.internet.internetjavafx;

import java.math.*;
import java.time.*;
import java.text.*;
import java.util.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.secure.securejavafx.*;

public class InterNetJavaFXSchema
implements IInterNetJavaFXSchema
{
	protected IInterNetSchemaObj schema = null;
	protected String clusterName = "system";
	protected ISecureClusterObj clusterObj = null;
	protected String tenantName = "system";
	protected ISecureTenantObj tenantObj = null;
	protected String secUserName = "system";
	protected ISecureSecUserObj secUserObj = null;
	protected ISecureSecSessionObj secSessionObj = null;
	protected ISecureJavaFXClusterFactory factoryCluster = null;
	protected ISecureJavaFXISOCcyFactory factoryISOCcy = null;
	protected ISecureJavaFXISOCtryFactory factoryISOCtry = null;
	protected ISecureJavaFXISOCtryCcyFactory factoryISOCtryCcy = null;
	protected ISecureJavaFXISOCtryLangFactory factoryISOCtryLang = null;
	protected ISecureJavaFXISOLangFactory factoryISOLang = null;
	protected ISecureJavaFXISOTZoneFactory factoryISOTZone = null;
	protected IInterNetJavaFXLicenseFactory factoryLicense = null;
	protected IInterNetJavaFXMajorVersionFactory factoryMajorVersion = null;
	protected IInterNetJavaFXMimeTypeFactory factoryMimeType = null;
	protected IInterNetJavaFXMinorVersionFactory factoryMinorVersion = null;
	protected ISecureJavaFXSecClusGrpFactory factorySecClusGrp = null;
	protected ISecureJavaFXSecClusGrpMembFactory factorySecClusGrpMemb = null;
	protected ISecureJavaFXSecClusRoleFactory factorySecClusRole = null;
	protected ISecureJavaFXSecClusRoleMembFactory factorySecClusRoleMemb = null;
	protected ISecureJavaFXSecSessionFactory factorySecSession = null;
	protected ISecureJavaFXSecSysGrpFactory factorySecSysGrp = null;
	protected ISecureJavaFXSecSysGrpIncFactory factorySecSysGrpInc = null;
	protected ISecureJavaFXSecSysGrpMembFactory factorySecSysGrpMemb = null;
	protected ISecureJavaFXSecSysRoleFactory factorySecSysRole = null;
	protected ISecureJavaFXSecSysRoleEnablesFactory factorySecSysRoleEnables = null;
	protected ISecureJavaFXSecSysRoleMembFactory factorySecSysRoleMemb = null;
	protected ISecureJavaFXSecTentGrpFactory factorySecTentGrp = null;
	protected ISecureJavaFXSecTentGrpMembFactory factorySecTentGrpMemb = null;
	protected ISecureJavaFXSecTentRoleFactory factorySecTentRole = null;
	protected ISecureJavaFXSecTentRoleMembFactory factorySecTentRoleMemb = null;
	protected ISecureJavaFXSecUserFactory factorySecUser = null;
	protected ISecureJavaFXSecUserEMConfFactory factorySecUserEMConf = null;
	protected ISecureJavaFXSecUserPWHistoryFactory factorySecUserPWHistory = null;
	protected ISecureJavaFXSecUserPWResetFactory factorySecUserPWReset = null;
	protected ISecureJavaFXSecUserPasswordFactory factorySecUserPassword = null;
	protected IInterNetJavaFXSubProjectFactory factorySubProject = null;
	protected ISecureJavaFXSysClusterFactory factorySysCluster = null;
	protected ISecureJavaFXTableInfoFactory factoryTableInfo = null;
	protected ISecureJavaFXTenantFactory factoryTenant = null;
	protected IInterNetJavaFXTldFactory factoryTld = null;
	protected IInterNetJavaFXTopDomainFactory factoryTopDomain = null;
	protected IInterNetJavaFXTopProjectFactory factoryTopProject = null;
	protected IInterNetJavaFXURLProtocolFactory factoryURLProtocol = null;

	public InterNetJavaFXSchema() {
		InterNetJavaFX.init();
	}

	public ISecureSchemaObj getSchema() {
		return( schema );
	}

	public void setSchema( ISecureSchemaObj argSchema ) {
		final String S_ProcName = "setSchema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		if( ! ( argSchema instanceof IInterNetSchemaObj ) ) {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"argSchema",
				argSchema,
				"IInterNetSchemaObj" );
		}
		schema = (IInterNetSchemaObj)argSchema;
	}

	public String getClusterName() {
		return( clusterName );
	}

	public void setClusterName( String argClusterName ) {
		final String S_ProcName = "setClusterName";
		if( ( argClusterName == null ) || ( argClusterName.length() <= 0 ) ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				1,
				"argClusterName" );
		}
		clusterName = argClusterName;
		clusterObj = null;
	}

	public ISecureClusterObj getClusterObj() {
		if( clusterObj == null ) {
			if( schema != null ) {
				clusterObj = schema.getClusterTableObj().readClusterByUDomNameIdx( clusterName );
			}
			if( clusterObj == null ) {
				throw IYCFDataNotFoundException.getService().getInstance( getClass(),
					"getClusterObj",
					"UniqueDomainName",
					"UniqueDomainName",
					clusterName );
			}
		}
		else {
			throw IYCFRuntimeException.getService().getInstance( getClass(),
				"getClusterObj",
				String.format(Inz.x("cflib.common.CannotResolveWithoutCnx"), "Cluster"),
				String.format(Inz.s("cflib.common.CannotResolveWithoutCnx"), "Cluster") );
		}
		return( clusterObj );
	}

	public String getTenantName() {
		return( tenantName );
	}

	public void setTenantName( String argTenantName ) {
		final String S_ProcName = "setTenantName";
		if( ( argTenantName == null ) || ( argTenantName.length() <= 0 ) ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				1,
				"argTenantName" );
		}
		tenantName = argTenantName;
		tenantObj = null;
	}

	public ISecureTenantObj getTenantObj() {
		if( tenantObj == null ) {
			if( schema != null ) {
				tenantObj = schema.getTenantTableObj().readTenantByUNameIdx( getClusterObj().getRequiredId(), tenantName );
			}
			if( tenantObj == null ) {
				throw IYCFDataNotFoundException.getService().getInstance( getClass(),
					"getTenantObj",
					"UniqueTenantName",
					"UniqueTenantName",
					new Object() {	protected CFLibDbKeyHash256 clusterId = getClusterObj().getRequiredId();
						protected String name = tenantName; } );
			}
		}
		else {
			throw IYCFRuntimeException.getService().getInstance( getClass(),
				"getTenantObj",
				String.format(Inz.x("cflib.common.CannotResolveWithoutCnx"), "Tenant"),
				String.format(Inz.s("cflib.common.CannotResolveWithoutCnx"), "Tenant") );
		}
		return( tenantObj );
	}

	public String getSecUserName() {
		return( secUserName );
	}

	public void setSecUserName( String argSecUserName ) {
		final String S_ProcName = "setSecUserName";
		if( ( argSecUserName == null ) || ( argSecUserName.length() <= 0 ) ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				1,
				"argSecUserName" );
		}
		secUserName = argSecUserName;
		secUserObj = null;
	}

	public ISecureSecUserObj getSecUserObj() {
		if( secUserObj == null ) {
			if( schema != null ) {
				secUserObj = schema.getSecUserTableObj().readSecUserByULoginIdx( secUserName );
			}
			if( secUserObj == null ) {
				throw IYCFDataNotFoundException.getService().getInstance( getClass(),
					"getSecUserObj",
					"UniqueLogin",
					"UniqueLogin",
					secUserName );

			}
		}
		else {
			throw IYCFRuntimeException.getService().getInstance( getClass(),
				"getSecUserObj",
				String.format(Inz.x("cflib.common.CannotResolveWithoutCnx"), "SecUser"),
				String.format(Inz.s("cflib.common.CannotResolveWithoutCnx"), "SecUser") );
		}
		return( secUserObj );
	}

	public ISecureSecSessionObj getSecSessionObj() {
		if( secSessionObj == null ) {
			if( schema != null ) {
				getClusterObj();
				getTenantObj();
				getSecUserObj();
				secSessionObj = schema.getSecSessionTableObj().newInstance();
				ISecureSecSessionEditObj sessionEdit = secSessionObj.beginEdit();
				sessionEdit.setRequiredSecUserId( secUserObj.getPKey() );
				sessionEdit.setRequiredStart( LocalDateTime.now() );
				sessionEdit.setOptionalFinish( null );
				secSessionObj = sessionEdit.create();
				sessionEdit = null;
			}
		}
		else {
			throw IYCFRuntimeException.getService().getInstance( getClass(),
				"getSecSessionObj",
				String.format(Inz.x("cflib.common.CannotResolveWithoutCnx"), "SecSession"),
				String.format(Inz.s("cflib.common.CannotResolveWithoutCnx"), "SecSession") );
		}
		return( secSessionObj );
	}

	public ISecureJavaFXClusterFactory getClusterFactory() {
		if( factoryCluster == null ) {
			factoryCluster = new SecureJavaFXClusterFactory( this );
		}
		return( factoryCluster );
	}

	public ISecureJavaFXISOCcyFactory getISOCcyFactory() {
		if( factoryISOCcy == null ) {
			factoryISOCcy = new SecureJavaFXISOCcyFactory( this );
		}
		return( factoryISOCcy );
	}

	public ISecureJavaFXISOCtryFactory getISOCtryFactory() {
		if( factoryISOCtry == null ) {
			factoryISOCtry = new SecureJavaFXISOCtryFactory( this );
		}
		return( factoryISOCtry );
	}

	public ISecureJavaFXISOCtryCcyFactory getISOCtryCcyFactory() {
		if( factoryISOCtryCcy == null ) {
			factoryISOCtryCcy = new SecureJavaFXISOCtryCcyFactory( this );
		}
		return( factoryISOCtryCcy );
	}

	public ISecureJavaFXISOCtryLangFactory getISOCtryLangFactory() {
		if( factoryISOCtryLang == null ) {
			factoryISOCtryLang = new SecureJavaFXISOCtryLangFactory( this );
		}
		return( factoryISOCtryLang );
	}

	public ISecureJavaFXISOLangFactory getISOLangFactory() {
		if( factoryISOLang == null ) {
			factoryISOLang = new SecureJavaFXISOLangFactory( this );
		}
		return( factoryISOLang );
	}

	public ISecureJavaFXISOTZoneFactory getISOTZoneFactory() {
		if( factoryISOTZone == null ) {
			factoryISOTZone = new SecureJavaFXISOTZoneFactory( this );
		}
		return( factoryISOTZone );
	}

	public IInterNetJavaFXLicenseFactory getLicenseFactory() {
		if( factoryLicense == null ) {
			factoryLicense = new InterNetJavaFXLicenseFactory( this );
		}
		return( factoryLicense );
	}

	public IInterNetJavaFXMajorVersionFactory getMajorVersionFactory() {
		if( factoryMajorVersion == null ) {
			factoryMajorVersion = new InterNetJavaFXMajorVersionFactory( this );
		}
		return( factoryMajorVersion );
	}

	public IInterNetJavaFXMimeTypeFactory getMimeTypeFactory() {
		if( factoryMimeType == null ) {
			factoryMimeType = new InterNetJavaFXMimeTypeFactory( this );
		}
		return( factoryMimeType );
	}

	public IInterNetJavaFXMinorVersionFactory getMinorVersionFactory() {
		if( factoryMinorVersion == null ) {
			factoryMinorVersion = new InterNetJavaFXMinorVersionFactory( this );
		}
		return( factoryMinorVersion );
	}

	public ISecureJavaFXSecClusGrpFactory getSecClusGrpFactory() {
		if( factorySecClusGrp == null ) {
			factorySecClusGrp = new SecureJavaFXSecClusGrpFactory( this );
		}
		return( factorySecClusGrp );
	}

	public ISecureJavaFXSecClusGrpMembFactory getSecClusGrpMembFactory() {
		if( factorySecClusGrpMemb == null ) {
			factorySecClusGrpMemb = new SecureJavaFXSecClusGrpMembFactory( this );
		}
		return( factorySecClusGrpMemb );
	}

	public ISecureJavaFXSecClusRoleFactory getSecClusRoleFactory() {
		if( factorySecClusRole == null ) {
			factorySecClusRole = new SecureJavaFXSecClusRoleFactory( this );
		}
		return( factorySecClusRole );
	}

	public ISecureJavaFXSecClusRoleMembFactory getSecClusRoleMembFactory() {
		if( factorySecClusRoleMemb == null ) {
			factorySecClusRoleMemb = new SecureJavaFXSecClusRoleMembFactory( this );
		}
		return( factorySecClusRoleMemb );
	}

	public ISecureJavaFXSecSessionFactory getSecSessionFactory() {
		if( factorySecSession == null ) {
			factorySecSession = new SecureJavaFXSecSessionFactory( this );
		}
		return( factorySecSession );
	}

	public ISecureJavaFXSecSysGrpFactory getSecSysGrpFactory() {
		if( factorySecSysGrp == null ) {
			factorySecSysGrp = new SecureJavaFXSecSysGrpFactory( this );
		}
		return( factorySecSysGrp );
	}

	public ISecureJavaFXSecSysGrpIncFactory getSecSysGrpIncFactory() {
		if( factorySecSysGrpInc == null ) {
			factorySecSysGrpInc = new SecureJavaFXSecSysGrpIncFactory( this );
		}
		return( factorySecSysGrpInc );
	}

	public ISecureJavaFXSecSysGrpMembFactory getSecSysGrpMembFactory() {
		if( factorySecSysGrpMemb == null ) {
			factorySecSysGrpMemb = new SecureJavaFXSecSysGrpMembFactory( this );
		}
		return( factorySecSysGrpMemb );
	}

	public ISecureJavaFXSecSysRoleFactory getSecSysRoleFactory() {
		if( factorySecSysRole == null ) {
			factorySecSysRole = new SecureJavaFXSecSysRoleFactory( this );
		}
		return( factorySecSysRole );
	}

	public ISecureJavaFXSecSysRoleEnablesFactory getSecSysRoleEnablesFactory() {
		if( factorySecSysRoleEnables == null ) {
			factorySecSysRoleEnables = new SecureJavaFXSecSysRoleEnablesFactory( this );
		}
		return( factorySecSysRoleEnables );
	}

	public ISecureJavaFXSecSysRoleMembFactory getSecSysRoleMembFactory() {
		if( factorySecSysRoleMemb == null ) {
			factorySecSysRoleMemb = new SecureJavaFXSecSysRoleMembFactory( this );
		}
		return( factorySecSysRoleMemb );
	}

	public ISecureJavaFXSecTentGrpFactory getSecTentGrpFactory() {
		if( factorySecTentGrp == null ) {
			factorySecTentGrp = new SecureJavaFXSecTentGrpFactory( this );
		}
		return( factorySecTentGrp );
	}

	public ISecureJavaFXSecTentGrpMembFactory getSecTentGrpMembFactory() {
		if( factorySecTentGrpMemb == null ) {
			factorySecTentGrpMemb = new SecureJavaFXSecTentGrpMembFactory( this );
		}
		return( factorySecTentGrpMemb );
	}

	public ISecureJavaFXSecTentRoleFactory getSecTentRoleFactory() {
		if( factorySecTentRole == null ) {
			factorySecTentRole = new SecureJavaFXSecTentRoleFactory( this );
		}
		return( factorySecTentRole );
	}

	public ISecureJavaFXSecTentRoleMembFactory getSecTentRoleMembFactory() {
		if( factorySecTentRoleMemb == null ) {
			factorySecTentRoleMemb = new SecureJavaFXSecTentRoleMembFactory( this );
		}
		return( factorySecTentRoleMemb );
	}

	public ISecureJavaFXSecUserFactory getSecUserFactory() {
		if( factorySecUser == null ) {
			factorySecUser = new SecureJavaFXSecUserFactory( this );
		}
		return( factorySecUser );
	}

	public ISecureJavaFXSecUserEMConfFactory getSecUserEMConfFactory() {
		if( factorySecUserEMConf == null ) {
			factorySecUserEMConf = new SecureJavaFXSecUserEMConfFactory( this );
		}
		return( factorySecUserEMConf );
	}

	public ISecureJavaFXSecUserPWHistoryFactory getSecUserPWHistoryFactory() {
		if( factorySecUserPWHistory == null ) {
			factorySecUserPWHistory = new SecureJavaFXSecUserPWHistoryFactory( this );
		}
		return( factorySecUserPWHistory );
	}

	public ISecureJavaFXSecUserPWResetFactory getSecUserPWResetFactory() {
		if( factorySecUserPWReset == null ) {
			factorySecUserPWReset = new SecureJavaFXSecUserPWResetFactory( this );
		}
		return( factorySecUserPWReset );
	}

	public ISecureJavaFXSecUserPasswordFactory getSecUserPasswordFactory() {
		if( factorySecUserPassword == null ) {
			factorySecUserPassword = new SecureJavaFXSecUserPasswordFactory( this );
		}
		return( factorySecUserPassword );
	}

	public IInterNetJavaFXSubProjectFactory getSubProjectFactory() {
		if( factorySubProject == null ) {
			factorySubProject = new InterNetJavaFXSubProjectFactory( this );
		}
		return( factorySubProject );
	}

	public ISecureJavaFXSysClusterFactory getSysClusterFactory() {
		if( factorySysCluster == null ) {
			factorySysCluster = new SecureJavaFXSysClusterFactory( this );
		}
		return( factorySysCluster );
	}

	public ISecureJavaFXTableInfoFactory getTableInfoFactory() {
		if( factoryTableInfo == null ) {
			factoryTableInfo = new SecureJavaFXTableInfoFactory( this );
		}
		return( factoryTableInfo );
	}

	public ISecureJavaFXTenantFactory getTenantFactory() {
		if( factoryTenant == null ) {
			factoryTenant = new SecureJavaFXTenantFactory( this );
		}
		return( factoryTenant );
	}

	public IInterNetJavaFXTldFactory getTldFactory() {
		if( factoryTld == null ) {
			factoryTld = new InterNetJavaFXTldFactory( this );
		}
		return( factoryTld );
	}

	public IInterNetJavaFXTopDomainFactory getTopDomainFactory() {
		if( factoryTopDomain == null ) {
			factoryTopDomain = new InterNetJavaFXTopDomainFactory( this );
		}
		return( factoryTopDomain );
	}

	public IInterNetJavaFXTopProjectFactory getTopProjectFactory() {
		if( factoryTopProject == null ) {
			factoryTopProject = new InterNetJavaFXTopProjectFactory( this );
		}
		return( factoryTopProject );
	}

	public IInterNetJavaFXURLProtocolFactory getURLProtocolFactory() {
		if( factoryURLProtocol == null ) {
			factoryURLProtocol = new InterNetJavaFXURLProtocolFactory( this );
		}
		return( factoryURLProtocol );
	}
}
