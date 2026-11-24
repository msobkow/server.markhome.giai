// Description: Java 25 Instance Edit Object interface for BusModel SchemaDef.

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

package server.markhome.giai.v1_1.internet.internetobj;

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
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

public interface IBusModelSchemaDefEditObj
	extends IBusModelSchemaDefObj, IBusModelScopeEditObj
{
	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelSchemaDefObj.
	 */
	IBusModelSchemaDefObj getOrigAsSchemaDef();

	/**
	 *	Get the IInterNetMinorVersionObj instance referenced by the MinorVersion key.
	 *
	 *	@return	The IInterNetMinorVersionObj instance referenced by the MinorVersion key.
	 */
	IInterNetMinorVersionObj getRequiredContainerMinorVersion();

	/**
	 *	Get the required IInterNetMinorVersionObj instance referenced by the MinorVersion key.
	 *
	 *	@return	The required IInterNetMinorVersionObj instance referenced by the MinorVersion key.
	 */
	IInterNetMinorVersionObj getRequiredContainerMinorVersion( boolean forceRead );

	/**
	 *	Set the IInterNetMinorVersionObj instance referenced by the MinorVersion key.
	 *
	 *	@param	value	the IInterNetMinorVersionObj instance to be referenced by the MinorVersion key.
	 */
	void setRequiredContainerMinorVersion( IInterNetMinorVersionObj value );

	/**
	 *	Get a list IBusModelTableObj instances referenced by the Tables key.
	 *
	 *	@return	The (potentially empty) list of IBusModelTableObj instances referenced by the Tables key.
	 */
	List<IBusModelTableObj> getOptionalComponentsTables();

	/**
	 *	Get a list IBusModelValueObj instances referenced by the Types key.
	 *
	 *	@return	The (potentially empty) list of IBusModelValueObj instances referenced by the Types key.
	 */
	List<IBusModelValueObj> getOptionalComponentsTypes();

	/**
	 *	Get a list IBusModelSchemaRefObj instances referenced by the SchemaRefs key.
	 *
	 *	@return	The (potentially empty) list of IBusModelSchemaRefObj instances referenced by the SchemaRefs key.
	 */
	List<IBusModelSchemaRefObj> getOptionalComponentsSchemaRefs();

	/**
	 *	Get a list IBusModelTweakObj instances referenced by the Tweaks key.
	 *
	 *	@return	The (potentially empty) list of IBusModelTweakObj instances referenced by the Tweaks key.
	 */
	List<IBusModelTweakObj> getOptionalComponentsTweaks();

	/**
	 *	Get a list IBusModelSchemaRoleObj instances referenced by the Roles key.
	 *
	 *	@return	The (potentially empty) list of IBusModelSchemaRoleObj instances referenced by the Roles key.
	 */
	List<IBusModelSchemaRoleObj> getOptionalComponentsRoles();

	/**
	 *	Get the ISecureTenantObj instance referenced by the CTenant key.
	 *
	 *	@return	The ISecureTenantObj instance referenced by the CTenant key.
	 */
	ISecureTenantObj getRequiredOwnerCTenant();

	/**
	 *	Get the required ISecureTenantObj instance referenced by the CTenant key.
	 *
	 *	@return	The required ISecureTenantObj instance referenced by the CTenant key.
	 */
	ISecureTenantObj getRequiredOwnerCTenant( boolean forceRead );

	/**
	 *	Set the ISecureTenantObj instance referenced by the CTenant key.
	 *
	 *	@param	value	the ISecureTenantObj instance to be referenced by the CTenant key.
	 */
	void setRequiredOwnerCTenant( ISecureTenantObj value );

	/**
	 *	Get the required ICFKeyHash256 attribute CTenantId.
	 *
	 *	@return	The required ICFKeyHash256 attribute CTenantId.
	 */
	ICFKeyHash256 getRequiredCTenantId();

	/**
	 *	Get the required ICFKeyHash256 attribute MinorVersionId.
	 *
	 *	@return	The required ICFKeyHash256 attribute MinorVersionId.
	 */
	ICFKeyHash256 getRequiredMinorVersionId();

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
	 *	Get the optional String attribute DbName.
	 *
	 *	@return	The optional String attribute DbName.
	 */
	String getOptionalDbName();

	/**
	 *	Set the optional String attribute DbName.
	 *
	 *	@param value The optional String attribute DbName value to be applied.
	 */
	void setOptionalDbName(String value);

	/**
	 *	Get the optional String attribute ShortName.
	 *
	 *	@return	The optional String attribute ShortName.
	 */
	String getOptionalShortName();

	/**
	 *	Set the optional String attribute ShortName.
	 *
	 *	@param value The optional String attribute ShortName value to be applied.
	 */
	void setOptionalShortName(String value);

	/**
	 *	Get the optional String attribute Label.
	 *
	 *	@return	The optional String attribute Label.
	 */
	String getOptionalLabel();

	/**
	 *	Set the optional String attribute Label.
	 *
	 *	@param value The optional String attribute Label value to be applied.
	 */
	void setOptionalLabel(String value);

	/**
	 *	Get the optional String attribute ShortDescription.
	 *
	 *	@return	The optional String attribute ShortDescription.
	 */
	String getOptionalShortDescription();

	/**
	 *	Set the optional String attribute ShortDescription.
	 *
	 *	@param value The optional String attribute ShortDescription value to be applied.
	 */
	void setOptionalShortDescription(String value);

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
	 *	Get the required String attribute CopyrightPeriod.
	 *
	 *	@return	The required String attribute CopyrightPeriod.
	 */
	String getRequiredCopyrightPeriod();

	/**
	 *	Set the required String attribute CopyrightPeriod.
	 *
	 *	@param value The required String attribute CopyrightPeriod value to be applied.
	 */
	void setRequiredCopyrightPeriod(String value);

	/**
	 *	Get the required String attribute CopyrightHolder.
	 *
	 *	@return	The required String attribute CopyrightHolder.
	 */
	String getRequiredCopyrightHolder();

	/**
	 *	Set the required String attribute CopyrightHolder.
	 *
	 *	@param value The required String attribute CopyrightHolder value to be applied.
	 */
	void setRequiredCopyrightHolder(String value);

	/**
	 *	Get the required String attribute AuthorEMail.
	 *
	 *	@return	The required String attribute AuthorEMail.
	 */
	String getRequiredAuthorEMail();

	/**
	 *	Set the required String attribute AuthorEMail.
	 *
	 *	@param value The required String attribute AuthorEMail value to be applied.
	 */
	void setRequiredAuthorEMail(String value);

	/**
	 *	Get the required String attribute ProjectURL.
	 *
	 *	@return	The required String attribute ProjectURL.
	 */
	String getRequiredProjectURL();

	/**
	 *	Set the required String attribute ProjectURL.
	 *
	 *	@param value The required String attribute ProjectURL value to be applied.
	 */
	void setRequiredProjectURL(String value);

	/**
	 *	Get the required String attribute PublishURI.
	 *
	 *	@return	The required String attribute PublishURI.
	 */
	String getRequiredPublishURI();

	/**
	 *	Set the required String attribute PublishURI.
	 *
	 *	@param value The required String attribute PublishURI value to be applied.
	 */
	void setRequiredPublishURI(String value);

}
