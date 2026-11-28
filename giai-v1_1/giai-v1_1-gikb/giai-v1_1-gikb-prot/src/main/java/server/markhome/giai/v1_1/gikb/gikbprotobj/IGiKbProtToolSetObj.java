// Description: Java 25 Object interface for GiKbProt ToolSet.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikbprotobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;

public interface IGiKbProtToolSetObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbProtToolSet.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Realise this instance of a ToolSet.
	 *
	 *	@return	GiKbProtToolSetObj instance which should be subsequently referenced.
	 */
	IGiKbProtToolSetObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbProtToolSetObj the reference to the cached or read (realised) instance.
	 */
	IGiKbProtToolSetObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbProtToolSetObj the reference to the cached or read (realised) instance.
	 */
	IGiKbProtToolSetObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this ToolSet instance.
	 *
	 *	@return	The newly locked IGiKbProtToolSetEditObj edition of this instance.
	 */
	IGiKbProtToolSetEditObj beginEdit();

	/**
	 *	End this edition of this ToolSet instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this ToolSet instance.
	 *
	 *	@return	The IGiKbProtToolSetEditObj edition of this instance.
	 */
	IGiKbProtToolSetEditObj getEdit();

	/**
	 *	Get the current edition of this ToolSet instance as a IGiKbProtToolSetEditObj.
	 *
	 *	@return	The IGiKbProtToolSetEditObj edition of this instance.
	 */
	IGiKbProtToolSetEditObj getEditAsToolSet();

	/**
	 *	Get the IGiKbProtToolSetTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbProtToolSetTableObj table cache which manages this instance.
	 */
	IGiKbProtToolSetTableObj getToolSetTable();

	/**
	 *	Get the IGiKbProtSchemaObj schema cache which manages this instance.
	 *
	 *	@return	IGiKbProtSchemaObj schema cache which manages this instance.
	 */
	IGiKbProtSchemaObj getSchema();

	/**
	 *	Set the IGiKbProtSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	IGiKbProtSchemaObj schema cache which manages this instance.
	 */
	void setSchema(IGiKbProtSchemaObj schema);

	/**
	 *	Get the IGiKbProtToolSet instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtToolSet instance which currently backs this object.
	 */
	IGiKbProtToolSet getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbProtToolSet value );

	/**
	 *	Get the IGiKbProtToolSet instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtToolSet instance which currently backs this object.
	 */
	IGiKbProtToolSet getToolSetRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	Short primary key for this instance.
	 */
	Short getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param Short primary key value for this instance.
	 */
	void setPKey( Short value );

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
	 *	Get the required IGiKbProtToolObj instance referenced by the Tool0 key.
	 *
	 *	@return	The required IGiKbProtToolObj instance referenced by the Tool0 key.
	 */
	IGiKbProtToolObj getRequiredLookupTool0();

	/**
	 *	Get the required IGiKbProtToolObj instance referenced by the Tool0 key.
	 *
	 *	@return	The required IGiKbProtToolObj instance referenced by the Tool0 key.
	 */
	IGiKbProtToolObj getRequiredLookupTool0( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool1 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool1 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool1();

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool1 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool1 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool1( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool2 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool2 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool2();

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool2 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool2 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool2( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool3 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool3 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool3();

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool3 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool3 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool3( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool4 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool4 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool4();

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool4 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool4 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool4( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool5 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool5 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool5();

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool5 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool5 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool5( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool6 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool6 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool6();

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool6 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool6 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool6( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool7 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool7 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool7();

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool7 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool7 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool7( boolean forceRead );

	/**
	 *	Get the required short attribute Id.
	 *
	 *	@return	The required short attribute Id.
	 */
	short getRequiredId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Get the optional String attribute Descr.
	 *
	 *	@return	The optional String attribute Descr.
	 */
	String getOptionalDescr();

	/**
	 *	Get the optional String attribute RevisionString.
	 *
	 *	@return	The optional String attribute RevisionString.
	 */
	String getOptionalRevisionString();

	/**
	 *	Get the required boolean attribute IsSupported.
	 *
	 *	@return	The required boolean attribute IsSupported.
	 */
	boolean getRequiredIsSupported();

	/**
	 *	Get the required boolean attribute Generate.
	 *
	 *	@return	The required boolean attribute Generate.
	 */
	boolean getRequiredGenerate();

	/**
	 *	Get the required short attribute ToolId0.
	 *
	 *	@return	The required short attribute ToolId0.
	 */
	short getRequiredToolId0();

	/**
	 *	Get the optional Short attribute ToolId1.
	 *
	 *	@return	The optional Short attribute ToolId1.
	 */
	Short getOptionalToolId1();

	/**
	 *	Get the optional Short attribute ToolId2.
	 *
	 *	@return	The optional Short attribute ToolId2.
	 */
	Short getOptionalToolId2();

	/**
	 *	Get the optional Short attribute ToolId3.
	 *
	 *	@return	The optional Short attribute ToolId3.
	 */
	Short getOptionalToolId3();

	/**
	 *	Get the optional Short attribute ToolId4.
	 *
	 *	@return	The optional Short attribute ToolId4.
	 */
	Short getOptionalToolId4();

	/**
	 *	Get the optional Short attribute ToolId5.
	 *
	 *	@return	The optional Short attribute ToolId5.
	 */
	Short getOptionalToolId5();

	/**
	 *	Get the optional Short attribute ToolId6.
	 *
	 *	@return	The optional Short attribute ToolId6.
	 */
	Short getOptionalToolId6();

	/**
	 *	Get the optional Short attribute ToolId7.
	 *
	 *	@return	The optional Short attribute ToolId7.
	 */
	Short getOptionalToolId7();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
