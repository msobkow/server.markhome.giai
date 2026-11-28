// Description: Java 25 Public Instance Edit Object interface for GiKb ToolSet.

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

package server.markhome.giai.v1_1.gikb.gikbpubobj;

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

import server.markhome.giai.v1_1.gikb.gikbpub.*;

public interface IGiKbPubToolSetEditObj
	extends IGiKbPubToolSetObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbPubToolSetObj.
	 */
	IGiKbPubToolSetObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbPubToolSetObj.
	 */
	IGiKbPubToolSetObj getOrigAsToolSet();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbPubToolSetObj create();

	/*
	 *	Update the instance.
	 */
	IGiKbPubToolSetEditObj update();

	/*
	 *	Delete the instance.
	 */
	IGiKbPubToolSetEditObj deleteInstance();

	/**
	 *	Get the IGiKbPubToolObj instance referenced by the Tool0 key.
	 *
	 *	@return	The IGiKbPubToolObj instance referenced by the Tool0 key.
	 */
	IGiKbPubToolObj getRequiredLookupTool0();

	/**
	 *	Get the required IGiKbPubToolObj instance referenced by the Tool0 key.
	 *
	 *	@return	The required IGiKbPubToolObj instance referenced by the Tool0 key.
	 */
	IGiKbPubToolObj getRequiredLookupTool0( boolean forceRead );

	/**
	 *	Set the IGiKbPubToolObj instance referenced by the Tool0 key.
	 *
	 *	@param	value	the IGiKbPubToolObj instance to be referenced by the Tool0 key.
	 */
	void setRequiredLookupTool0( IGiKbPubToolObj value );

	/**
	 *	Get the IGiKbPubToolObj instance referenced by the Tool1 key.
	 *
	 *	@return	The IGiKbPubToolObj instance referenced by the Tool1 key.
	 */
	IGiKbPubToolObj getOptionalLookupTool1();

	/**
	 *	Get the optional IGiKbPubToolObj instance referenced by the Tool1 key.
	 *
	 *	@return	The optional IGiKbPubToolObj instance referenced by the Tool1 key.
	 */
	IGiKbPubToolObj getOptionalLookupTool1( boolean forceRead );

	/**
	 *	Set the IGiKbPubToolObj instance referenced by the Tool1 key.
	 *
	 *	@param	value	the IGiKbPubToolObj instance to be referenced by the Tool1 key.
	 */
	void setOptionalLookupTool1( IGiKbPubToolObj value );

	/**
	 *	Get the IGiKbPubToolObj instance referenced by the Tool2 key.
	 *
	 *	@return	The IGiKbPubToolObj instance referenced by the Tool2 key.
	 */
	IGiKbPubToolObj getOptionalLookupTool2();

	/**
	 *	Get the optional IGiKbPubToolObj instance referenced by the Tool2 key.
	 *
	 *	@return	The optional IGiKbPubToolObj instance referenced by the Tool2 key.
	 */
	IGiKbPubToolObj getOptionalLookupTool2( boolean forceRead );

	/**
	 *	Set the IGiKbPubToolObj instance referenced by the Tool2 key.
	 *
	 *	@param	value	the IGiKbPubToolObj instance to be referenced by the Tool2 key.
	 */
	void setOptionalLookupTool2( IGiKbPubToolObj value );

	/**
	 *	Get the IGiKbPubToolObj instance referenced by the Tool3 key.
	 *
	 *	@return	The IGiKbPubToolObj instance referenced by the Tool3 key.
	 */
	IGiKbPubToolObj getOptionalLookupTool3();

	/**
	 *	Get the optional IGiKbPubToolObj instance referenced by the Tool3 key.
	 *
	 *	@return	The optional IGiKbPubToolObj instance referenced by the Tool3 key.
	 */
	IGiKbPubToolObj getOptionalLookupTool3( boolean forceRead );

	/**
	 *	Set the IGiKbPubToolObj instance referenced by the Tool3 key.
	 *
	 *	@param	value	the IGiKbPubToolObj instance to be referenced by the Tool3 key.
	 */
	void setOptionalLookupTool3( IGiKbPubToolObj value );

	/**
	 *	Get the IGiKbPubToolObj instance referenced by the Tool4 key.
	 *
	 *	@return	The IGiKbPubToolObj instance referenced by the Tool4 key.
	 */
	IGiKbPubToolObj getOptionalLookupTool4();

	/**
	 *	Get the optional IGiKbPubToolObj instance referenced by the Tool4 key.
	 *
	 *	@return	The optional IGiKbPubToolObj instance referenced by the Tool4 key.
	 */
	IGiKbPubToolObj getOptionalLookupTool4( boolean forceRead );

	/**
	 *	Set the IGiKbPubToolObj instance referenced by the Tool4 key.
	 *
	 *	@param	value	the IGiKbPubToolObj instance to be referenced by the Tool4 key.
	 */
	void setOptionalLookupTool4( IGiKbPubToolObj value );

	/**
	 *	Get the IGiKbPubToolObj instance referenced by the Tool5 key.
	 *
	 *	@return	The IGiKbPubToolObj instance referenced by the Tool5 key.
	 */
	IGiKbPubToolObj getOptionalLookupTool5();

	/**
	 *	Get the optional IGiKbPubToolObj instance referenced by the Tool5 key.
	 *
	 *	@return	The optional IGiKbPubToolObj instance referenced by the Tool5 key.
	 */
	IGiKbPubToolObj getOptionalLookupTool5( boolean forceRead );

	/**
	 *	Set the IGiKbPubToolObj instance referenced by the Tool5 key.
	 *
	 *	@param	value	the IGiKbPubToolObj instance to be referenced by the Tool5 key.
	 */
	void setOptionalLookupTool5( IGiKbPubToolObj value );

	/**
	 *	Get the IGiKbPubToolObj instance referenced by the Tool6 key.
	 *
	 *	@return	The IGiKbPubToolObj instance referenced by the Tool6 key.
	 */
	IGiKbPubToolObj getOptionalLookupTool6();

	/**
	 *	Get the optional IGiKbPubToolObj instance referenced by the Tool6 key.
	 *
	 *	@return	The optional IGiKbPubToolObj instance referenced by the Tool6 key.
	 */
	IGiKbPubToolObj getOptionalLookupTool6( boolean forceRead );

	/**
	 *	Set the IGiKbPubToolObj instance referenced by the Tool6 key.
	 *
	 *	@param	value	the IGiKbPubToolObj instance to be referenced by the Tool6 key.
	 */
	void setOptionalLookupTool6( IGiKbPubToolObj value );

	/**
	 *	Get the IGiKbPubToolObj instance referenced by the Tool7 key.
	 *
	 *	@return	The IGiKbPubToolObj instance referenced by the Tool7 key.
	 */
	IGiKbPubToolObj getOptionalLookupTool7();

	/**
	 *	Get the optional IGiKbPubToolObj instance referenced by the Tool7 key.
	 *
	 *	@return	The optional IGiKbPubToolObj instance referenced by the Tool7 key.
	 */
	IGiKbPubToolObj getOptionalLookupTool7( boolean forceRead );

	/**
	 *	Set the IGiKbPubToolObj instance referenced by the Tool7 key.
	 *
	 *	@param	value	the IGiKbPubToolObj instance to be referenced by the Tool7 key.
	 */
	void setOptionalLookupTool7( IGiKbPubToolObj value );

	/**
	 *	Get the required short attribute Id.
	 *
	 *	@return	The required short attribute Id.
	 */
	short getRequiredId();

	/**
	 *	Set the required short attribute Id.
	 *
	 *	@param value The required short attribute Id value to be applied.
	 */
	void setRequiredId(short value);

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
	 *	Get the optional String attribute Descr.
	 *
	 *	@return	The optional String attribute Descr.
	 */
	String getOptionalDescr();

	/**
	 *	Set the optional String attribute Descr.
	 *
	 *	@param value The optional String attribute Descr value to be applied.
	 */
	void setOptionalDescr(String value);

	/**
	 *	Get the optional String attribute RevisionString.
	 *
	 *	@return	The optional String attribute RevisionString.
	 */
	String getOptionalRevisionString();

	/**
	 *	Set the optional String attribute RevisionString.
	 *
	 *	@param value The optional String attribute RevisionString value to be applied.
	 */
	void setOptionalRevisionString(String value);

	/**
	 *	Get the required boolean attribute IsSupported.
	 *
	 *	@return	The required boolean attribute IsSupported.
	 */
	boolean getRequiredIsSupported();

	/**
	 *	Set the required boolean attribute IsSupported.
	 *
	 *	@param value The required boolean attribute IsSupported value to be applied.
	 */
	void setRequiredIsSupported(boolean value);

	/**
	 *	Get the required boolean attribute Generate.
	 *
	 *	@return	The required boolean attribute Generate.
	 */
	boolean getRequiredGenerate();

	/**
	 *	Set the required boolean attribute Generate.
	 *
	 *	@param value The required boolean attribute Generate value to be applied.
	 */
	void setRequiredGenerate(boolean value);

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

	public void copyRecToOrig();
	public void copyOrigToRec();

}
