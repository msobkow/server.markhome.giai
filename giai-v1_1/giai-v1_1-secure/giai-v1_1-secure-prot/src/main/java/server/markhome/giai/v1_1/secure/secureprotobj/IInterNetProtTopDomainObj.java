// Description: Java 25 Object interface for InterNetProt TopDomain.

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

package server.markhome.giai.v1_1.secure.secureprotobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IInterNetProtTopDomainObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IInterNetProtTopDomain.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Get the user who created this instance.
	 *
	 *	@return	The ISecurePubSecUserObj instance who created this instance.
	 */
	ISecurePubSecUserObj getCreatedBy();

	/**
	 *	Get the LocalDateTime this instance was created.
	 *
	 *	@return	The LocalDateTime value for the creation time of the instance.
	 */
	LocalDateTime getCreatedAt();

	/**
	 *	Get the user who updated this instance.
	 *
	 *	@return	The ISecurePubSecUserObj instance who updated this instance.
	 */
	ISecurePubSecUserObj getUpdatedBy();

	/**
	 *	Get the LocalDateTime date-time this instance was updated.
	 *
	 *	@return	The LocalDateTime value for the create time of the instance.
	 */
	LocalDateTime getUpdatedAt();
	/**
	 *	Realise this instance of a TopDomain.
	 *
	 *	@return	InterNetProtTopDomainObj instance which should be subsequently referenced.
	 */
	IInterNetProtTopDomainObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IInterNetProtTopDomainObj the reference to the cached or read (realised) instance.
	 */
	IInterNetProtTopDomainObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IInterNetProtTopDomainObj the reference to the cached or read (realised) instance.
	 */
	IInterNetProtTopDomainObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this TopDomain instance.
	 *
	 *	@return	The newly locked IInterNetProtTopDomainEditObj edition of this instance.
	 */
	IInterNetProtTopDomainEditObj beginEdit();

	/**
	 *	End this edition of this TopDomain instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this TopDomain instance.
	 *
	 *	@return	The IInterNetProtTopDomainEditObj edition of this instance.
	 */
	IInterNetProtTopDomainEditObj getEdit();

	/**
	 *	Get the current edition of this TopDomain instance as a IInterNetProtTopDomainEditObj.
	 *
	 *	@return	The IInterNetProtTopDomainEditObj edition of this instance.
	 */
	IInterNetProtTopDomainEditObj getEditAsTopDomain();

	/**
	 *	Get the IInterNetProtTopDomainTableObj table cache which manages this instance.
	 *
	 *	@return	IInterNetProtTopDomainTableObj table cache which manages this instance.
	 */
	IInterNetProtTopDomainTableObj getTopDomainTable();

	/**
	 *	Get the IInterNetProtSchemaObj schema cache which manages this instance.
	 *
	 *	@return	IInterNetProtSchemaObj schema cache which manages this instance.
	 */
	IInterNetProtSchemaObj getSchema();

	/**
	 *	Set the IInterNetProtSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	IInterNetProtSchemaObj schema cache which manages this instance.
	 */
	void setSchema(IInterNetProtSchemaObj schema);

	/**
	 *	Get the IInterNetProtTopDomain instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IInterNetProtTopDomain instance which currently backs this object.
	 */
	IInterNetProtTopDomain getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IInterNetProtTopDomain value );

	/**
	 *	Get the IInterNetProtTopDomain instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IInterNetProtTopDomain instance which currently backs this object.
	 */
	IInterNetProtTopDomain getTopDomainRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	CFDbKeyHash256 primary key for this instance.
	 */
	CFDbKeyHash256 getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param CFDbKeyHash256 primary key value for this instance.
	 */
	void setPKey( CFDbKeyHash256 value );

	/**
	 *	Is this a new instance?
	 *
	 *	@return	True if this is a new instance, otherwise false if it has
	 *		been read, locked, or created.
	 */
	boolean getIsNew();

	/**
	 *	Indicate whether this is a new instance.
	 *	<p>
	 *	This method should only be used by implementation internals.
	 *
	 *	@param	True if this is a new instance, otherwise false.
	 */
	void setIsNew( boolean value );

	/**
	 *	Get the required IInterNetProtTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IInterNetProtTenantObj instance referenced by the Tenant key.
	 */
	ISecurePubTenantObj getRequiredOwnerTenant();

	/**
	 *	Get the required ISecureProtTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required ISecureProtTenantObj instance referenced by the Tenant key.
	 */
	ISecurePubTenantObj getRequiredOwnerTenant( boolean forceRead );

	/**
	 *	Get the required IInterNetProtTldObj instance referenced by the ParentTld key.
	 *
	 *	@return	The required IInterNetProtTldObj instance referenced by the ParentTld key.
	 */
	IInterNetProtTldObj getRequiredContainerParentTld();

	/**
	 *	Get the required IInterNetProtTldObj instance referenced by the ParentTld key.
	 *
	 *	@return	The required IInterNetProtTldObj instance referenced by the ParentTld key.
	 */
	IInterNetProtTldObj getRequiredContainerParentTld( boolean forceRead );

	/**
	 *	Get the array of optional IInterNetProtTopProjectObj array of instances referenced by the TopProject key.
	 *
	 *	@return	The optional IInterNetProtTopProjectObj[] array of instances referenced by the TopProject key.
	 */
	List<IInterNetProtTopProjectObj> getOptionalComponentsTopProject();

	/**
	 *	Get the array of optional IInterNetProtTopProjectObj array of instances referenced by the TopProject key.
	 *
	 *	@return	The optional IInterNetProtTopProjectObj[] array of instances referenced by the TopProject key.
	 */
	List<IInterNetProtTopProjectObj> getOptionalComponentsTopProject( boolean forceRead );

	/**
	 *	Get the array of optional IInterNetProtLicenseObj array of instances referenced by the License key.
	 *
	 *	@return	The optional IInterNetProtLicenseObj[] array of instances referenced by the License key.
	 */
	List<IInterNetProtLicenseObj> getOptionalComponentsLicense();

	/**
	 *	Get the array of optional IInterNetProtLicenseObj array of instances referenced by the License key.
	 *
	 *	@return	The optional IInterNetProtLicenseObj[] array of instances referenced by the License key.
	 */
	List<IInterNetProtLicenseObj> getOptionalComponentsLicense( boolean forceRead );

	/**
	 *	Get the required ICFKeyHash256 attribute Id.
	 *
	 *	@return	The required ICFKeyHash256 attribute Id.
	 */
	ICFKeyHash256 getRequiredId();

	/**
	 *	Get the required ICFKeyHash256 attribute TenantId.
	 *
	 *	@return	The required ICFKeyHash256 attribute TenantId.
	 */
	ICFKeyHash256 getRequiredTenantId();

	/**
	 *	Get the required ICFKeyHash256 attribute TldId.
	 *
	 *	@return	The required ICFKeyHash256 attribute TldId.
	 */
	ICFKeyHash256 getRequiredTldId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Get the optional String attribute Description.
	 *
	 *	@return	The optional String attribute Description.
	 */
	String getOptionalDescription();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
