// Description: Java 25 Object interface for BusModelPub Chain.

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

package server.markhome.giai.v1_1.busmodel.busmodelpubobj;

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
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IBusModelPubChainObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IBusModelPubChain.CLASS_CODE, but the Obj layer relies on class code translation to map those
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
	 *	Realise this instance of a Chain.
	 *
	 *	@return	BusModelPubChainObj instance which should be subsequently referenced.
	 */
	IBusModelPubChainObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IBusModelPubChainObj the reference to the cached or read (realised) instance.
	 */
	IBusModelPubChainObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IBusModelPubChainObj the reference to the cached or read (realised) instance.
	 */
	IBusModelPubChainObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this Chain instance.
	 *
	 *	@return	The newly locked IBusModelPubChainEditObj edition of this instance.
	 */
	IBusModelPubChainEditObj beginEdit();

	/**
	 *	End this edition of this Chain instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this Chain instance.
	 *
	 *	@return	The IBusModelPubChainEditObj edition of this instance.
	 */
	IBusModelPubChainEditObj getEdit();

	/**
	 *	Get the current edition of this Chain instance as a IBusModelPubChainEditObj.
	 *
	 *	@return	The IBusModelPubChainEditObj edition of this instance.
	 */
	IBusModelPubChainEditObj getEditAsChain();

	/**
	 *	Get the IBusModelPubChainTableObj table cache which manages this instance.
	 *
	 *	@return	IBusModelPubChainTableObj table cache which manages this instance.
	 */
	IBusModelPubChainTableObj getChainTable();

	/**
	 *	Get the IBusModelPubSchemaObj schema cache which manages this instance.
	 *
	 *	@return	IBusModelPubSchemaObj schema cache which manages this instance.
	 */
	IBusModelPubSchemaObj getSchema();

	/**
	 *	Set the IBusModelPubSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	IBusModelPubSchemaObj schema cache which manages this instance.
	 */
	void setSchema(IBusModelPubSchemaObj schema);

	/**
	 *	Get the IBusModelPubChain instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelPubChain instance which currently backs this object.
	 */
	IBusModelPubChain getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IBusModelPubChain value );

	/**
	 *	Get the IBusModelPubChain instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelPubChain instance which currently backs this object.
	 */
	IBusModelPubChain getChainRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	ICFKeyHash256 primary key for this instance.
	 */
	ICFKeyHash256 getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param ICFKeyHash256 primary key value for this instance.
	 */
	void setPKey( ICFKeyHash256 value );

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
	 *	Get the required IBusModelPubTableObj instance referenced by the Table key.
	 *
	 *	@return	The required IBusModelPubTableObj instance referenced by the Table key.
	 */
	IBusModelPubTableObj getRequiredContainerTable();

	/**
	 *	Get the required IBusModelPubTableObj instance referenced by the Table key.
	 *
	 *	@return	The required IBusModelPubTableObj instance referenced by the Table key.
	 */
	IBusModelPubTableObj getRequiredContainerTable( boolean forceRead );

	/**
	 *	Get the optional IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The optional IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelPubSchemaDefObj getOptionalLookupDefSchema();

	/**
	 *	Get the optional IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The optional IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelPubSchemaDefObj getOptionalLookupDefSchema( boolean forceRead );

	/**
	 *	Get the required IBusModelPubRelationObj instance referenced by the PrevRel key.
	 *
	 *	@return	The required IBusModelPubRelationObj instance referenced by the PrevRel key.
	 */
	IBusModelPubRelationObj getRequiredLookupPrevRel();

	/**
	 *	Get the required IBusModelPubRelationObj instance referenced by the PrevRel key.
	 *
	 *	@return	The required IBusModelPubRelationObj instance referenced by the PrevRel key.
	 */
	IBusModelPubRelationObj getRequiredLookupPrevRel( boolean forceRead );

	/**
	 *	Get the required IBusModelPubRelationObj instance referenced by the NextRel key.
	 *
	 *	@return	The required IBusModelPubRelationObj instance referenced by the NextRel key.
	 */
	IBusModelPubRelationObj getRequiredLookupNextRel();

	/**
	 *	Get the required IBusModelPubRelationObj instance referenced by the NextRel key.
	 *
	 *	@return	The required IBusModelPubRelationObj instance referenced by the NextRel key.
	 */
	IBusModelPubRelationObj getRequiredLookupNextRel( boolean forceRead );

	/**
	 *	Get the required CFDbKeyHash256 attribute Id.
	 *
	 *	@return	The required CFDbKeyHash256 attribute Id.
	 */
	CFDbKeyHash256 getRequiredId();

	/**
	 *	Get the optional CFDbKeyHash256 attribute DefSchemaId.
	 *
	 *	@return	The optional CFDbKeyHash256 attribute DefSchemaId.
	 */
	CFDbKeyHash256 getOptionalDefSchemaId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Get the optional String attribute ShortName.
	 *
	 *	@return	The optional String attribute ShortName.
	 */
	String getOptionalShortName();

	/**
	 *	Get the optional String attribute Label.
	 *
	 *	@return	The optional String attribute Label.
	 */
	String getOptionalLabel();

	/**
	 *	Get the optional String attribute ShortDescription.
	 *
	 *	@return	The optional String attribute ShortDescription.
	 */
	String getOptionalShortDescription();

	/**
	 *	Get the optional String attribute Description.
	 *
	 *	@return	The optional String attribute Description.
	 */
	String getOptionalDescription();

	/**
	 *	Get the required CFDbKeyHash256 attribute TableId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute TableId.
	 */
	CFDbKeyHash256 getRequiredTableId();

	/**
	 *	Get the optional String attribute Suffix.
	 *
	 *	@return	The optional String attribute Suffix.
	 */
	String getOptionalSuffix();

	/**
	 *	Get the required CFDbKeyHash256 attribute PrevRelationId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute PrevRelationId.
	 */
	CFDbKeyHash256 getRequiredPrevRelationId();

	/**
	 *	Get the required CFDbKeyHash256 attribute NextRelationId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute NextRelationId.
	 */
	CFDbKeyHash256 getRequiredNextRelationId();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

	IIntNetPubSubProjectObj getProject();
	IIntNetPubTopDomainObj getCompany();
	IBusModelPubSchemaDefObj getSchemaDef();
	IIntNetPubMinorVersionObj getVersion();
	String getVersionString();
	String getPackedVersionString();
	Boolean isColumnInOwnerRelation();

}
