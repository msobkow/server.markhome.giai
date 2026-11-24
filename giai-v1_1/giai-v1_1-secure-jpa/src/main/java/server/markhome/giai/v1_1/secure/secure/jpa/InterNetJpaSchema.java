// Description: Java 25 JPA implementation of a InterNet schema.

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

package server.markhome.giai.v1_1.secure.secure.jpa;
//package server.markhome.giai.v1_1.internet.secure.jpa;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.net.InetAddress;
import java.util.*;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.concurrent.atomic.*;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.CFXmlUtil;

import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.secure.jpa.InterNetJpaHooksSchema;

import server.markhome.giai.v1_1.secure.secure.buff.SecureBuffSchema;
import server.markhome.giai.v1_1.secure.secure.buff.SecureBuffFactoryService;
import server.markhome.giai.v1_1.internet.internet.buff.InterNetBuffSchema;
import server.markhome.giai.v1_1.internet.internet.buff.InterNetBuffFactoryService;

public class InterNetJpaSchema
	implements IInterNetSchema,
		ISecureSchema
{
	private static InterNetJpaHooksSchema internetJpaHooksSchema = null;

	protected ISecureClusterTable tableCluster;
	protected ISecureISOCcyTable tableISOCcy;
	protected ISecureISOCtryTable tableISOCtry;
	protected ISecureISOCtryCcyTable tableISOCtryCcy;
	protected ISecureISOCtryLangTable tableISOCtryLang;
	protected ISecureISOLangTable tableISOLang;
	protected ISecureISOTZoneTable tableISOTZone;
	protected IInterNetLicenseTable tableLicense;
	protected IInterNetMajorVersionTable tableMajorVersion;
	protected IInterNetMimeTypeTable tableMimeType;
	protected IInterNetMinorVersionTable tableMinorVersion;
	protected ISecureSecClusGrpTable tableSecClusGrp;
	protected ISecureSecClusGrpMembTable tableSecClusGrpMemb;
	protected ISecureSecClusRoleTable tableSecClusRole;
	protected ISecureSecClusRoleMembTable tableSecClusRoleMemb;
	protected ISecureSecSessionTable tableSecSession;
	protected ISecureSecSysGrpTable tableSecSysGrp;
	protected ISecureSecSysGrpIncTable tableSecSysGrpInc;
	protected ISecureSecSysGrpMembTable tableSecSysGrpMemb;
	protected ISecureSecSysRoleTable tableSecSysRole;
	protected ISecureSecSysRoleEnablesTable tableSecSysRoleEnables;
	protected ISecureSecSysRoleMembTable tableSecSysRoleMemb;
	protected ISecureSecTentGrpTable tableSecTentGrp;
	protected ISecureSecTentGrpMembTable tableSecTentGrpMemb;
	protected ISecureSecTentRoleTable tableSecTentRole;
	protected ISecureSecTentRoleMembTable tableSecTentRoleMemb;
	protected ISecureSecUserTable tableSecUser;
	protected ISecureSecUserEMConfTable tableSecUserEMConf;
	protected ISecureSecUserPWHistoryTable tableSecUserPWHistory;
	protected ISecureSecUserPWResetTable tableSecUserPWReset;
	protected ISecureSecUserPasswordTable tableSecUserPassword;
	protected IInterNetSubProjectTable tableSubProject;
	protected ISecureSysClusterTable tableSysCluster;
	protected ISecureTableInfoTable tableTableInfo;
	protected ISecureTenantTable tableTenant;
	protected IInterNetTldTable tableTld;
	protected IInterNetTopDomainTable tableTopDomain;
	protected IInterNetTopProjectTable tableTopProject;
	protected IInterNetURLProtocolTable tableURLProtocol;


	@Override
	public int initClassMapEntries(int value) {
		return( IInterNetSchema.doInitClassMapEntries(value) );
	}

	@Override
	public void wireRecConstructors() {
		ISecureSchema.ClassMapEntry entry;
		entry = IInterNetSchema.getClassMapByBackingClassCode(IInterNetLicense.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IInterNetLicense ret = new InterNetJpaLicense();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(InterNetJpaSchema.class, "wireRecConstructors", 0, "IInterNetSchema.getClassMapByBackingClassCode(IInterNetLicense.CLASS_CODE)[" + IInterNetLicense.CLASS_CODE + "]");
		}
	
		entry = IInterNetSchema.getClassMapByBackingClassCode(IInterNetMajorVersion.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IInterNetMajorVersion ret = new InterNetJpaMajorVersion();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(InterNetJpaSchema.class, "wireRecConstructors", 0, "IInterNetSchema.getClassMapByBackingClassCode(IInterNetMajorVersion.CLASS_CODE)[" + IInterNetMajorVersion.CLASS_CODE + "]");
		}
	
		entry = IInterNetSchema.getClassMapByBackingClassCode(IInterNetMimeType.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IInterNetMimeType ret = new InterNetJpaMimeType();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(InterNetJpaSchema.class, "wireRecConstructors", 0, "IInterNetSchema.getClassMapByBackingClassCode(IInterNetMimeType.CLASS_CODE)[" + IInterNetMimeType.CLASS_CODE + "]");
		}
	
		entry = IInterNetSchema.getClassMapByBackingClassCode(IInterNetMinorVersion.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IInterNetMinorVersion ret = new InterNetJpaMinorVersion();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(InterNetJpaSchema.class, "wireRecConstructors", 0, "IInterNetSchema.getClassMapByBackingClassCode(IInterNetMinorVersion.CLASS_CODE)[" + IInterNetMinorVersion.CLASS_CODE + "]");
		}
	
		entry = IInterNetSchema.getClassMapByBackingClassCode(IInterNetSubProject.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IInterNetSubProject ret = new InterNetJpaSubProject();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(InterNetJpaSchema.class, "wireRecConstructors", 0, "IInterNetSchema.getClassMapByBackingClassCode(IInterNetSubProject.CLASS_CODE)[" + IInterNetSubProject.CLASS_CODE + "]");
		}
	
		entry = IInterNetSchema.getClassMapByBackingClassCode(IInterNetTld.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IInterNetTld ret = new InterNetJpaTld();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(InterNetJpaSchema.class, "wireRecConstructors", 0, "IInterNetSchema.getClassMapByBackingClassCode(IInterNetTld.CLASS_CODE)[" + IInterNetTld.CLASS_CODE + "]");
		}
	
		entry = IInterNetSchema.getClassMapByBackingClassCode(IInterNetTopDomain.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IInterNetTopDomain ret = new InterNetJpaTopDomain();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(InterNetJpaSchema.class, "wireRecConstructors", 0, "IInterNetSchema.getClassMapByBackingClassCode(IInterNetTopDomain.CLASS_CODE)[" + IInterNetTopDomain.CLASS_CODE + "]");
		}
	
		entry = IInterNetSchema.getClassMapByBackingClassCode(IInterNetTopProject.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IInterNetTopProject ret = new InterNetJpaTopProject();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(InterNetJpaSchema.class, "wireRecConstructors", 0, "IInterNetSchema.getClassMapByBackingClassCode(IInterNetTopProject.CLASS_CODE)[" + IInterNetTopProject.CLASS_CODE + "]");
		}
	
		entry = IInterNetSchema.getClassMapByBackingClassCode(IInterNetURLProtocol.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IInterNetURLProtocol ret = new InterNetJpaURLProtocol();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(InterNetJpaSchema.class, "wireRecConstructors", 0, "IInterNetSchema.getClassMapByBackingClassCode(IInterNetURLProtocol.CLASS_CODE)[" + IInterNetURLProtocol.CLASS_CODE + "]");
		}
	
	}

	@Override
	public void wireTableTableInstances() {
		if (tableLicense == null || !(tableLicense instanceof InterNetJpaLicenseTable)) {
			tableLicense = new InterNetJpaLicenseTable(this);
		}
		if (tableMajorVersion == null || !(tableMajorVersion instanceof InterNetJpaMajorVersionTable)) {
			tableMajorVersion = new InterNetJpaMajorVersionTable(this);
		}
		if (tableMimeType == null || !(tableMimeType instanceof InterNetJpaMimeTypeTable)) {
			tableMimeType = new InterNetJpaMimeTypeTable(this);
		}
		if (tableMinorVersion == null || !(tableMinorVersion instanceof InterNetJpaMinorVersionTable)) {
			tableMinorVersion = new InterNetJpaMinorVersionTable(this);
		}
		if (tableSubProject == null || !(tableSubProject instanceof InterNetJpaSubProjectTable)) {
			tableSubProject = new InterNetJpaSubProjectTable(this);
		}
		if (tableTld == null || !(tableTld instanceof InterNetJpaTldTable)) {
			tableTld = new InterNetJpaTldTable(this);
		}
		if (tableTopDomain == null || !(tableTopDomain instanceof InterNetJpaTopDomainTable)) {
			tableTopDomain = new InterNetJpaTopDomainTable(this);
		}
		if (tableTopProject == null || !(tableTopProject instanceof InterNetJpaTopProjectTable)) {
			tableTopProject = new InterNetJpaTopProjectTable(this);
		}
		if (tableURLProtocol == null || !(tableURLProtocol instanceof InterNetJpaURLProtocolTable)) {
			tableURLProtocol = new InterNetJpaURLProtocolTable(this);
		}
	}

	@Override		
	public ISecureSchema getSecureSchema() {
		return( ISecureSchema.getBackingSecure() );
	}

	@Override
	public void setSecureSchema(ISecureSchema schema) {
		ISecureSchema.setBackingSecure(schema);
		schema.wireRecConstructors();
	}

	@Override		
	public IInterNetSchema getInterNetSchema() {
		return( IInterNetSchema.getBackingInterNet() );
	}

	@Override
	public void setInterNetSchema(IInterNetSchema schema) {
		IInterNetSchema.setBackingInterNet(schema);
		schema.wireRecConstructors();
	}

	public static InterNetJpaHooksSchema getJpaHooksSchema() {
		return( internetJpaHooksSchema );
	}

	public static void setJpaHooksSchema(InterNetJpaHooksSchema jpaHooksSchema) {
		internetJpaHooksSchema = jpaHooksSchema;
	}

	@Override
	public ISecureFactory getSecureFactory() {
		ISecureSchema sch = ISecureSchema.getBackingSecure();
		if (sch == null) {
			return null;
		}
		else {
			return(sch.getSecureFactory());
		}
	}
	
	@Override
	public SecureBuffFactoryService getSecureBuffFactory() {
		return(SecureBuffSchema.getBuffHooksSchema().getFactoryService());
	}

	@Override
	public IInterNetFactory getInterNetFactory() {
		return(InterNetJpaSchema.getJpaHooksSchema().getFactoryService());
	}

	@Override
	public InterNetBuffFactoryService getInterNetBuffFactory() {
		return((InterNetBuffFactoryService)(InterNetBuffSchema.getBuffHooksSchema().getFactoryService()));
	}

	public InterNetJpaSchemaService getSchemaService() {
		return( InterNetJpaSchema.getJpaHooksSchema().getSchemaService() );
	}

	public InterNetJpaSchema() {

		tableCluster = null;
		tableISOCcy = null;
		tableISOCtry = null;
		tableISOCtryCcy = null;
		tableISOCtryLang = null;
		tableISOLang = null;
		tableISOTZone = null;
		tableLicense = null;
		tableMajorVersion = null;
		tableMimeType = null;
		tableMinorVersion = null;
		tableSecClusGrp = null;
		tableSecClusGrpMemb = null;
		tableSecClusRole = null;
		tableSecClusRoleMemb = null;
		tableSecSession = null;
		tableSecSysGrp = null;
		tableSecSysGrpInc = null;
		tableSecSysGrpMemb = null;
		tableSecSysRole = null;
		tableSecSysRoleEnables = null;
		tableSecSysRoleMemb = null;
		tableSecTentGrp = null;
		tableSecTentGrpMemb = null;
		tableSecTentRole = null;
		tableSecTentRoleMemb = null;
		tableSecUser = null;
		tableSecUserEMConf = null;
		tableSecUserPWHistory = null;
		tableSecUserPWReset = null;
		tableSecUserPassword = null;
		tableSubProject = null;
		tableSysCluster = null;
		tableTableInfo = null;
		tableTenant = null;
		tableTld = null;
		tableTopDomain = null;
		tableTopProject = null;
		tableURLProtocol = null;
	}

	@Override
	public IInterNetSchema newSchema() {
		throw new CFMustOverrideException( getClass(), "newSchema" );
	}

	@Override
	public short nextISOCcyIdGen() {
		throw new CFNotImplementedYetException( getClass(), "nextISOCcyIdGen" );
	}

	@Override
	public short nextISOCtryIdGen() {
		throw new CFNotImplementedYetException( getClass(), "nextISOCtryIdGen" );
	}

	@Override
	public short nextISOLangIdGen() {
		throw new CFNotImplementedYetException( getClass(), "nextISOLangIdGen" );
	}

	@Override
	public short nextISOTZoneIdGen() {
		throw new CFNotImplementedYetException( getClass(), "nextISOTZoneIdGen" );
	}

	@Override
	public int nextTableInfoIdGen() {
		throw new CFNotImplementedYetException( getClass(), "nextTableInfoIdGen" );
	}

	@Override
	public int nextMimeTypeIdGen() {
		throw new CFNotImplementedYetException( getClass(), "nextMimeTypeIdGen" );
	}

	@Override
	public int nextURLProtocolIdGen() {
		throw new CFNotImplementedYetException( getClass(), "nextURLProtocolIdGen" );
	}

	@Override
	public CFDbKeyHash256 nextClusterIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSecSessionIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSecUserIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextTenantIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSecSysGrpIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSecClusGrpIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSecClusRoleIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSecTentGrpIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSecTentRoleIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextMajorVersionIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextMinorVersionIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSubProjectIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextTldIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextTopDomainIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextTopProjectIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextLicenseIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	public ISecureClusterTable getTableCluster() {
		return( tableCluster );
	}

	public void setTableCluster( ISecureClusterTable value ) {
		tableCluster = value;
	}

	public ISecureISOCcyTable getTableISOCcy() {
		return( tableISOCcy );
	}

	public void setTableISOCcy( ISecureISOCcyTable value ) {
		tableISOCcy = value;
	}

	public ISecureISOCtryTable getTableISOCtry() {
		return( tableISOCtry );
	}

	public void setTableISOCtry( ISecureISOCtryTable value ) {
		tableISOCtry = value;
	}

	public ISecureISOCtryCcyTable getTableISOCtryCcy() {
		return( tableISOCtryCcy );
	}

	public void setTableISOCtryCcy( ISecureISOCtryCcyTable value ) {
		tableISOCtryCcy = value;
	}

	public ISecureISOCtryLangTable getTableISOCtryLang() {
		return( tableISOCtryLang );
	}

	public void setTableISOCtryLang( ISecureISOCtryLangTable value ) {
		tableISOCtryLang = value;
	}

	public ISecureISOLangTable getTableISOLang() {
		return( tableISOLang );
	}

	public void setTableISOLang( ISecureISOLangTable value ) {
		tableISOLang = value;
	}

	public ISecureISOTZoneTable getTableISOTZone() {
		return( tableISOTZone );
	}

	public void setTableISOTZone( ISecureISOTZoneTable value ) {
		tableISOTZone = value;
	}

	public IInterNetLicenseTable getTableLicense() {
		return( tableLicense );
	}

	public void setTableLicense( IInterNetLicenseTable value ) {
		tableLicense = value;
	}

	public IInterNetMajorVersionTable getTableMajorVersion() {
		return( tableMajorVersion );
	}

	public void setTableMajorVersion( IInterNetMajorVersionTable value ) {
		tableMajorVersion = value;
	}

	public IInterNetMimeTypeTable getTableMimeType() {
		return( tableMimeType );
	}

	public void setTableMimeType( IInterNetMimeTypeTable value ) {
		tableMimeType = value;
	}

	public IInterNetMinorVersionTable getTableMinorVersion() {
		return( tableMinorVersion );
	}

	public void setTableMinorVersion( IInterNetMinorVersionTable value ) {
		tableMinorVersion = value;
	}

	public ISecureSecClusGrpTable getTableSecClusGrp() {
		return( tableSecClusGrp );
	}

	public void setTableSecClusGrp( ISecureSecClusGrpTable value ) {
		tableSecClusGrp = value;
	}

	public ISecureSecClusGrpMembTable getTableSecClusGrpMemb() {
		return( tableSecClusGrpMemb );
	}

	public void setTableSecClusGrpMemb( ISecureSecClusGrpMembTable value ) {
		tableSecClusGrpMemb = value;
	}

	public ISecureSecClusRoleTable getTableSecClusRole() {
		return( tableSecClusRole );
	}

	public void setTableSecClusRole( ISecureSecClusRoleTable value ) {
		tableSecClusRole = value;
	}

	public ISecureSecClusRoleMembTable getTableSecClusRoleMemb() {
		return( tableSecClusRoleMemb );
	}

	public void setTableSecClusRoleMemb( ISecureSecClusRoleMembTable value ) {
		tableSecClusRoleMemb = value;
	}

	public ISecureSecSessionTable getTableSecSession() {
		return( tableSecSession );
	}

	public void setTableSecSession( ISecureSecSessionTable value ) {
		tableSecSession = value;
	}

	public ISecureSecSysGrpTable getTableSecSysGrp() {
		return( tableSecSysGrp );
	}

	public void setTableSecSysGrp( ISecureSecSysGrpTable value ) {
		tableSecSysGrp = value;
	}

	public ISecureSecSysGrpIncTable getTableSecSysGrpInc() {
		return( tableSecSysGrpInc );
	}

	public void setTableSecSysGrpInc( ISecureSecSysGrpIncTable value ) {
		tableSecSysGrpInc = value;
	}

	public ISecureSecSysGrpMembTable getTableSecSysGrpMemb() {
		return( tableSecSysGrpMemb );
	}

	public void setTableSecSysGrpMemb( ISecureSecSysGrpMembTable value ) {
		tableSecSysGrpMemb = value;
	}

	public ISecureSecSysRoleTable getTableSecSysRole() {
		return( tableSecSysRole );
	}

	public void setTableSecSysRole( ISecureSecSysRoleTable value ) {
		tableSecSysRole = value;
	}

	public ISecureSecSysRoleEnablesTable getTableSecSysRoleEnables() {
		return( tableSecSysRoleEnables );
	}

	public void setTableSecSysRoleEnables( ISecureSecSysRoleEnablesTable value ) {
		tableSecSysRoleEnables = value;
	}

	public ISecureSecSysRoleMembTable getTableSecSysRoleMemb() {
		return( tableSecSysRoleMemb );
	}

	public void setTableSecSysRoleMemb( ISecureSecSysRoleMembTable value ) {
		tableSecSysRoleMemb = value;
	}

	public ISecureSecTentGrpTable getTableSecTentGrp() {
		return( tableSecTentGrp );
	}

	public void setTableSecTentGrp( ISecureSecTentGrpTable value ) {
		tableSecTentGrp = value;
	}

	public ISecureSecTentGrpMembTable getTableSecTentGrpMemb() {
		return( tableSecTentGrpMemb );
	}

	public void setTableSecTentGrpMemb( ISecureSecTentGrpMembTable value ) {
		tableSecTentGrpMemb = value;
	}

	public ISecureSecTentRoleTable getTableSecTentRole() {
		return( tableSecTentRole );
	}

	public void setTableSecTentRole( ISecureSecTentRoleTable value ) {
		tableSecTentRole = value;
	}

	public ISecureSecTentRoleMembTable getTableSecTentRoleMemb() {
		return( tableSecTentRoleMemb );
	}

	public void setTableSecTentRoleMemb( ISecureSecTentRoleMembTable value ) {
		tableSecTentRoleMemb = value;
	}

	public ISecureSecUserTable getTableSecUser() {
		return( tableSecUser );
	}

	public void setTableSecUser( ISecureSecUserTable value ) {
		tableSecUser = value;
	}

	public ISecureSecUserEMConfTable getTableSecUserEMConf() {
		return( tableSecUserEMConf );
	}

	public void setTableSecUserEMConf( ISecureSecUserEMConfTable value ) {
		tableSecUserEMConf = value;
	}

	public ISecureSecUserPWHistoryTable getTableSecUserPWHistory() {
		return( tableSecUserPWHistory );
	}

	public void setTableSecUserPWHistory( ISecureSecUserPWHistoryTable value ) {
		tableSecUserPWHistory = value;
	}

	public ISecureSecUserPWResetTable getTableSecUserPWReset() {
		return( tableSecUserPWReset );
	}

	public void setTableSecUserPWReset( ISecureSecUserPWResetTable value ) {
		tableSecUserPWReset = value;
	}

	public ISecureSecUserPasswordTable getTableSecUserPassword() {
		return( tableSecUserPassword );
	}

	public void setTableSecUserPassword( ISecureSecUserPasswordTable value ) {
		tableSecUserPassword = value;
	}

	public IInterNetSubProjectTable getTableSubProject() {
		return( tableSubProject );
	}

	public void setTableSubProject( IInterNetSubProjectTable value ) {
		tableSubProject = value;
	}

	public ISecureSysClusterTable getTableSysCluster() {
		return( tableSysCluster );
	}

	public void setTableSysCluster( ISecureSysClusterTable value ) {
		tableSysCluster = value;
	}

	public ISecureTableInfoTable getTableTableInfo() {
		return( tableTableInfo );
	}

	public void setTableTableInfo( ISecureTableInfoTable value ) {
		tableTableInfo = value;
	}

	public ISecureTenantTable getTableTenant() {
		return( tableTenant );
	}

	public void setTableTenant( ISecureTenantTable value ) {
		tableTenant = value;
	}

	public IInterNetTldTable getTableTld() {
		return( tableTld );
	}

	public void setTableTld( IInterNetTldTable value ) {
		tableTld = value;
	}

	public IInterNetTopDomainTable getTableTopDomain() {
		return( tableTopDomain );
	}

	public void setTableTopDomain( IInterNetTopDomainTable value ) {
		tableTopDomain = value;
	}

	public IInterNetTopProjectTable getTableTopProject() {
		return( tableTopProject );
	}

	public void setTableTopProject( IInterNetTopProjectTable value ) {
		tableTopProject = value;
	}

	public IInterNetURLProtocolTable getTableURLProtocol() {
		return( tableURLProtocol );
	}

	public void setTableURLProtocol( IInterNetURLProtocolTable value ) {
		tableURLProtocol = value;
	}

	public void bootstrapSchema(SecurePubTableData tableData[]) {
		ISecureSchema.getBackingSecure().bootstrapSchema(tableData);
	}

	public void bootstrapAllTablesSecurity(CFDbKeyHash256 clusterId, CFDbKeyHash256 tenantId, SecurePubTableData tableData[]) {
		ISecureSchema.getBackingSecure().bootstrapAllTablesSecurity(clusterId, tenantId, tableData);
	}
}
