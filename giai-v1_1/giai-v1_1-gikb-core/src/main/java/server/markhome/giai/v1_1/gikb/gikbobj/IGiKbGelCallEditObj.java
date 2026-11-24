// Description: Java 25 Instance Edit Object interface for GiKb GelCall.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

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
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public interface IGiKbGelCallEditObj
	extends IGiKbGelCallObj, IGiKbGelInstructionEditObj
{
	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbGelCallObj.
	 */
	IGiKbGelCallObj getOrigAsGelCall();

	/**
	 *	Get the IGiKbGelSequenceObj instance referenced by the SeqInst key.
	 *
	 *	@return	The IGiKbGelSequenceObj instance referenced by the SeqInst key.
	 */
	IGiKbGelSequenceObj getOptionalParentSeqInst();

	/**
	 *	Get the optional IGiKbGelSequenceObj instance referenced by the SeqInst key.
	 *
	 *	@return	The optional IGiKbGelSequenceObj instance referenced by the SeqInst key.
	 */
	IGiKbGelSequenceObj getOptionalParentSeqInst( boolean forceRead );

	/**
	 *	Set the IGiKbGelSequenceObj instance referenced by the SeqInst key.
	 *
	 *	@param	value	the IGiKbGelSequenceObj instance to be referenced by the SeqInst key.
	 */
	void setOptionalParentSeqInst( IGiKbGelSequenceObj value );

	/**
	 *	Get the IGiKbGelInstructionObj instance referenced by the CallInst key.
	 *
	 *	@return	The IGiKbGelInstructionObj instance referenced by the CallInst key.
	 */
	IGiKbGelInstructionObj getOptionalLookupCallInst();

	/**
	 *	Get the optional IGiKbGelInstructionObj instance referenced by the CallInst key.
	 *
	 *	@return	The optional IGiKbGelInstructionObj instance referenced by the CallInst key.
	 */
	IGiKbGelInstructionObj getOptionalLookupCallInst( boolean forceRead );

	/**
	 *	Set the IGiKbGelInstructionObj instance referenced by the CallInst key.
	 *
	 *	@param	value	the IGiKbGelInstructionObj instance to be referenced by the CallInst key.
	 */
	void setOptionalLookupCallInst( IGiKbGelInstructionObj value );

	/**
	 *	Get the IGiKbGelCallObj instance referenced by the PrevInst key.
	 *
	 *	@return	The IGiKbGelCallObj instance referenced by the PrevInst key.
	 */
	IGiKbGelCallObj getOptionalLookupPrevInst();

	/**
	 *	Get the optional IGiKbGelCallObj instance referenced by the PrevInst key.
	 *
	 *	@return	The optional IGiKbGelCallObj instance referenced by the PrevInst key.
	 */
	IGiKbGelCallObj getOptionalLookupPrevInst( boolean forceRead );

	/**
	 *	Set the IGiKbGelCallObj instance referenced by the PrevInst key.
	 *
	 *	@param	value	the IGiKbGelCallObj instance to be referenced by the PrevInst key.
	 */
	void setOptionalLookupPrevInst( IGiKbGelCallObj value );

	/**
	 *	Get the IGiKbGelCallObj instance referenced by the NextInst key.
	 *
	 *	@return	The IGiKbGelCallObj instance referenced by the NextInst key.
	 */
	IGiKbGelCallObj getOptionalLookupNextInst();

	/**
	 *	Get the optional IGiKbGelCallObj instance referenced by the NextInst key.
	 *
	 *	@return	The optional IGiKbGelCallObj instance referenced by the NextInst key.
	 */
	IGiKbGelCallObj getOptionalLookupNextInst( boolean forceRead );

	/**
	 *	Set the IGiKbGelCallObj instance referenced by the NextInst key.
	 *
	 *	@param	value	the IGiKbGelCallObj instance to be referenced by the NextInst key.
	 */
	void setOptionalLookupNextInst( IGiKbGelCallObj value );

	/**
	 *	Get the optional Long attribute SeqInstTenantId.
	 *
	 *	@return	The optional Long attribute SeqInstTenantId.
	 */
	Long getOptionalSeqInstTenantId();

	/**
	 *	Get the optional Long attribute SeqInstGelCacheId.
	 *
	 *	@return	The optional Long attribute SeqInstGelCacheId.
	 */
	Long getOptionalSeqInstGelCacheId();

	/**
	 *	Get the optional Long attribute SeqInstId.
	 *
	 *	@return	The optional Long attribute SeqInstId.
	 */
	Long getOptionalSeqInstId();

	/**
	 *	Get the optional Long attribute CallInstTenantId.
	 *
	 *	@return	The optional Long attribute CallInstTenantId.
	 */
	Long getOptionalCallInstTenantId();

	/**
	 *	Get the optional Long attribute CallInstGelCacheId.
	 *
	 *	@return	The optional Long attribute CallInstGelCacheId.
	 */
	Long getOptionalCallInstGelCacheId();

	/**
	 *	Get the optional Long attribute CallInstId.
	 *
	 *	@return	The optional Long attribute CallInstId.
	 */
	Long getOptionalCallInstId();

	/**
	 *	Get the optional Long attribute PrevInstTenantId.
	 *
	 *	@return	The optional Long attribute PrevInstTenantId.
	 */
	Long getOptionalPrevInstTenantId();

	/**
	 *	Get the optional Long attribute PrevInstGelCacheId.
	 *
	 *	@return	The optional Long attribute PrevInstGelCacheId.
	 */
	Long getOptionalPrevInstGelCacheId();

	/**
	 *	Get the optional Long attribute PrevInstGelInstId.
	 *
	 *	@return	The optional Long attribute PrevInstGelInstId.
	 */
	Long getOptionalPrevInstGelInstId();

	/**
	 *	Get the optional Long attribute NextInstTenantId.
	 *
	 *	@return	The optional Long attribute NextInstTenantId.
	 */
	Long getOptionalNextInstTenantId();

	/**
	 *	Get the optional Long attribute NextInstGelCacheId.
	 *
	 *	@return	The optional Long attribute NextInstGelCacheId.
	 */
	Long getOptionalNextInstGelCacheId();

	/**
	 *	Get the optional Long attribute NextInstGelInstId.
	 *
	 *	@return	The optional Long attribute NextInstGelInstId.
	 */
	Long getOptionalNextInstGelInstId();

}
