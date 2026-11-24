// Description: Java 25 Instance Edit Object interface for BusModel Tweak.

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

public interface IBusModelTweakEditObj
	extends IBusModelTweakObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IBusModelTweakObj.
	 */
	IBusModelTweakObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelTweakObj.
	 */
	IBusModelTweakObj getOrigAsTweak();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IBusModelTweakObj create();

	/*
	 *	Update the instance.
	 */
	BusModelTweakEditObj update();

	/*
	 *	Delete the instance.
	 */
	BusModelTweakEditObj deleteInstance();

	/**
	 *	Set the user who created this instance.
	 *
	 *	@param	value	The ISecureSecUserObj instance who created this instance.
	 */
	void setCreatedBy( ISecureSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was created.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setCreatedAt( LocalDateTime value );

	/**
	 *	Set the user who updated this instance.
	 *
	 *	@param	value	The ISecureSecUserObj instance who updated this instance.
	 */
	void setUpdatedBy( ISecureSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was updated.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setUpdatedAt( LocalDateTime value );

	/**
	 *	Get the IBusModelScopeObj instance referenced by the ScopeDef key.
	 *
	 *	@return	The IBusModelScopeObj instance referenced by the ScopeDef key.
	 */
	IBusModelScopeObj getRequiredContainerScopeDef();

	/**
	 *	Get the required IBusModelScopeObj instance referenced by the ScopeDef key.
	 *
	 *	@return	The required IBusModelScopeObj instance referenced by the ScopeDef key.
	 */
	IBusModelScopeObj getRequiredContainerScopeDef( boolean forceRead );

	/**
	 *	Set the IBusModelScopeObj instance referenced by the ScopeDef key.
	 *
	 *	@param	value	the IBusModelScopeObj instance to be referenced by the ScopeDef key.
	 */
	void setRequiredContainerScopeDef( IBusModelScopeObj value );

	/**
	 *	Get the IBusModelSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The IBusModelSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelSchemaDefObj getOptionalLookupDefSchema();

	/**
	 *	Get the optional IBusModelSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The optional IBusModelSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelSchemaDefObj getOptionalLookupDefSchema( boolean forceRead );

	/**
	 *	Set the IBusModelSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@param	value	the IBusModelSchemaDefObj instance to be referenced by the DefSchema key.
	 */
	void setOptionalLookupDefSchema( IBusModelSchemaDefObj value );

	/**
	 *	Get the required ICFKeyHash256 attribute TenantId.
	 *
	 *	@return	The required ICFKeyHash256 attribute TenantId.
	 */
	ICFKeyHash256 getRequiredTenantId();

	/**
	 *	Set the required ICFKeyHash256 attribute TenantId.
	 *
	 *	@param value The required ICFKeyHash256 attribute TenantId value to be applied.
	 */
	void setRequiredTenantId(ICFKeyHash256 value);

	/**
	 *	Get the required ICFKeyHash256 attribute ScopeId.
	 *
	 *	@return	The required ICFKeyHash256 attribute ScopeId.
	 */
	ICFKeyHash256 getRequiredScopeId();

	/**
	 *	Get the required ICFKeyHash256 attribute Id.
	 *
	 *	@return	The required ICFKeyHash256 attribute Id.
	 */
	ICFKeyHash256 getRequiredId();

	/**
	 *	Set the required ICFKeyHash256 attribute Id.
	 *
	 *	@param value The required ICFKeyHash256 attribute Id value to be applied.
	 */
	void setRequiredId(ICFKeyHash256 value);

	/**
	 *	Get the optional ICFKeyHash256 attribute DefSchemaTenantId.
	 *
	 *	@return	The optional ICFKeyHash256 attribute DefSchemaTenantId.
	 */
	ICFKeyHash256 getOptionalDefSchemaTenantId();

	/**
	 *	Set the optional ICFKeyHash256 attribute DefSchemaTenantId.
	 *
	 *	@param value The optional ICFKeyHash256 attribute DefSchemaTenantId value to be applied.
	 */
	void setOptionalDefSchemaTenantId(ICFKeyHash256 value);

	/**
	 *	Get the optional ICFKeyHash256 attribute DefSchemaId.
	 *
	 *	@return	The optional ICFKeyHash256 attribute DefSchemaId.
	 */
	ICFKeyHash256 getOptionalDefSchemaId();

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
	 *	Get the required boolean attribute ReplacesInherited.
	 *
	 *	@return	The required boolean attribute ReplacesInherited.
	 */
	boolean getRequiredReplacesInherited();

	/**
	 *	Set the required boolean attribute ReplacesInherited.
	 *
	 *	@param value The required boolean attribute ReplacesInherited value to be applied.
	 */
	void setRequiredReplacesInherited(boolean value);

	/**
	 *	Get the required String attribute TweakGelText.
	 *
	 *	@return	The required String attribute TweakGelText.
	 */
	String getRequiredTweakGelText();

	/**
	 *	Set the required String attribute TweakGelText.
	 *
	 *	@param value The required String attribute TweakGelText value to be applied.
	 */
	void setRequiredTweakGelText(String value);

	public void copyRecToOrig();
	public void copyOrigToRec();

}
