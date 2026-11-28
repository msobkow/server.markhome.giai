// Description: Java 25 Public Instance Edit Object interface for InterNet License.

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

package server.markhome.giai.v1_1.secure.securepubobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import org.apache.commons.text.StringEscapeUtils;

import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;

public interface IInterNetPubLicenseEditObj
	extends IInterNetPubLicenseObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IInterNetPubLicenseObj.
	 */
	IInterNetPubLicenseObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IInterNetPubLicenseObj.
	 */
	IInterNetPubLicenseObj getOrigAsLicense();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IInterNetPubLicenseObj create();

	/*
	 *	Update the instance.
	 */
	IInterNetPubLicenseEditObj update();

	/*
	 *	Delete the instance.
	 */
	IInterNetPubLicenseEditObj deleteInstance();

	/**
	 *	Get the ISecurePubTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The ISecurePubTenantObj instance referenced by the Tenant key.
	 */
	ISecurePubTenantObj getRequiredOwnerTenant();

	/**
	 *	Get the required ISecurePubTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required ISecurePubTenantObj instance referenced by the Tenant key.
	 */
	ISecurePubTenantObj getRequiredOwnerTenant( boolean forceRead );

	/**
	 *	Set the ISecurePubTenantObj instance referenced by the Tenant key.
	 *
	 *	@param	value	the ISecurePubTenantObj instance to be referenced by the Tenant key.
	 */
	void setRequiredOwnerTenant( ISecurePubTenantObj value );

	/**
	 *	Get the IInterNetPubTopDomainObj instance referenced by the TopDomain key.
	 *
	 *	@return	The IInterNetPubTopDomainObj instance referenced by the TopDomain key.
	 */
	IInterNetPubTopDomainObj getRequiredContainerTopDomain();

	/**
	 *	Get the required IInterNetPubTopDomainObj instance referenced by the TopDomain key.
	 *
	 *	@return	The required IInterNetPubTopDomainObj instance referenced by the TopDomain key.
	 */
	IInterNetPubTopDomainObj getRequiredContainerTopDomain( boolean forceRead );

	/**
	 *	Set the IInterNetPubTopDomainObj instance referenced by the TopDomain key.
	 *
	 *	@param	value	the IInterNetPubTopDomainObj instance to be referenced by the TopDomain key.
	 */
	void setRequiredContainerTopDomain( IInterNetPubTopDomainObj value );

	/**
	 *	Get the required CFDbKeyHash256 attribute Id.
	 *
	 *	@return	The required CFDbKeyHash256 attribute Id.
	 */
	CFDbKeyHash256 getRequiredId();

	/**
	 *	Set the required CFDbKeyHash256 attribute Id.
	 *
	 *	@param value The required CFDbKeyHash256 attribute Id value to be applied.
	 */
	void setRequiredId(CFDbKeyHash256 value);

	/**
	 *	Get the required CFDbKeyHash256 attribute TenantId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute TenantId.
	 */
	CFDbKeyHash256 getRequiredTenantId();

	/**
	 *	Get the required CFDbKeyHash256 attribute TopDomainId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute TopDomainId.
	 */
	CFDbKeyHash256 getRequiredTopDomainId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Set the required String attribute Name.
	 *
	 *	@param value The required String attribute Name value to be applied.
	 */
	void setRequiredName(String value);

	/**
	 *	Get the optional String attribute Description.
	 *
	 *	@return	The optional String attribute Description.
	 */
	String getOptionalDescription();

	/**
	 *	Set the optional String attribute Description.
	 *
	 *	@param value The optional String attribute Description value to be applied.
	 */
	void setOptionalDescription(String value);

	/**
	 *	Get the optional String attribute EmbeddedText.
	 *
	 *	@return	The optional String attribute EmbeddedText.
	 */
	String getOptionalEmbeddedText();

	/**
	 *	Set the optional String attribute EmbeddedText.
	 *
	 *	@param value The optional String attribute EmbeddedText value to be applied.
	 */
	void setOptionalEmbeddedText(String value);

	/**
	 *	Get the optional String attribute FullText.
	 *
	 *	@return	The optional String attribute FullText.
	 */
	String getOptionalFullText();

	/**
	 *	Set the optional String attribute FullText.
	 *
	 *	@param value The optional String attribute FullText value to be applied.
	 */
	void setOptionalFullText(String value);

	public void copyRecToOrig();
	public void copyOrigToRec();

}
