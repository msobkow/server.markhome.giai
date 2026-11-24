// Description: Java 25 JavaFX Schema Interface for InterNet.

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

/**
 *	The IInterNetJavaFXSchema defines the factory interface for the
 *	for the various panes and components used to construct a GUI interface
 *	using the JavaFX framework.
 */
public interface IInterNetJavaFXSchema
	extends ISecureJavaFXSchema
{
	ISecureSchemaObj getSchema();
	void setSchema( ISecureSchemaObj argSchema );

	String getClusterName();
	void setClusterName( String argClusterName );
	ISecureClusterObj getClusterObj();

	String getTenantName();
	void setTenantName( String argTenantName );
	ISecureTenantObj getTenantObj();

	String getSecUserName();
	void setSecUserName( String argSecUserName );
	ISecureSecUserObj getSecUserObj();

	ISecureSecSessionObj getSecSessionObj();

	public ISecureJavaFXClusterFactory getClusterFactory();

	public ISecureJavaFXISOCcyFactory getISOCcyFactory();

	public ISecureJavaFXISOCtryFactory getISOCtryFactory();

	public ISecureJavaFXISOCtryCcyFactory getISOCtryCcyFactory();

	public ISecureJavaFXISOCtryLangFactory getISOCtryLangFactory();

	public ISecureJavaFXISOLangFactory getISOLangFactory();

	public ISecureJavaFXISOTZoneFactory getISOTZoneFactory();

	public IInterNetJavaFXLicenseFactory getLicenseFactory();

	public IInterNetJavaFXMajorVersionFactory getMajorVersionFactory();

	public IInterNetJavaFXMimeTypeFactory getMimeTypeFactory();

	public IInterNetJavaFXMinorVersionFactory getMinorVersionFactory();

	public ISecureJavaFXSecClusGrpFactory getSecClusGrpFactory();

	public ISecureJavaFXSecClusGrpMembFactory getSecClusGrpMembFactory();

	public ISecureJavaFXSecClusRoleFactory getSecClusRoleFactory();

	public ISecureJavaFXSecClusRoleMembFactory getSecClusRoleMembFactory();

	public ISecureJavaFXSecSessionFactory getSecSessionFactory();

	public ISecureJavaFXSecSysGrpFactory getSecSysGrpFactory();

	public ISecureJavaFXSecSysGrpIncFactory getSecSysGrpIncFactory();

	public ISecureJavaFXSecSysGrpMembFactory getSecSysGrpMembFactory();

	public ISecureJavaFXSecSysRoleFactory getSecSysRoleFactory();

	public ISecureJavaFXSecSysRoleEnablesFactory getSecSysRoleEnablesFactory();

	public ISecureJavaFXSecSysRoleMembFactory getSecSysRoleMembFactory();

	public ISecureJavaFXSecTentGrpFactory getSecTentGrpFactory();

	public ISecureJavaFXSecTentGrpMembFactory getSecTentGrpMembFactory();

	public ISecureJavaFXSecTentRoleFactory getSecTentRoleFactory();

	public ISecureJavaFXSecTentRoleMembFactory getSecTentRoleMembFactory();

	public ISecureJavaFXSecUserFactory getSecUserFactory();

	public ISecureJavaFXSecUserEMConfFactory getSecUserEMConfFactory();

	public ISecureJavaFXSecUserPWHistoryFactory getSecUserPWHistoryFactory();

	public ISecureJavaFXSecUserPWResetFactory getSecUserPWResetFactory();

	public ISecureJavaFXSecUserPasswordFactory getSecUserPasswordFactory();

	public IInterNetJavaFXSubProjectFactory getSubProjectFactory();

	public ISecureJavaFXSysClusterFactory getSysClusterFactory();

	public ISecureJavaFXTableInfoFactory getTableInfoFactory();

	public ISecureJavaFXTenantFactory getTenantFactory();

	public IInterNetJavaFXTldFactory getTldFactory();

	public IInterNetJavaFXTopDomainFactory getTopDomainFactory();

	public IInterNetJavaFXTopProjectFactory getTopProjectFactory();

	public IInterNetJavaFXURLProtocolFactory getURLProtocolFactory();
}
