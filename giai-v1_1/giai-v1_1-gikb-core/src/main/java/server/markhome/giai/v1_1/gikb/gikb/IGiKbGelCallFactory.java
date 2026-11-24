
// Description: Java JPA Factory interface for GelCall.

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

package server.markhome.giai.v1_1.gikb.gikb;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/*
 *	IGiKbGelCallFactory interface for GelCall
 */
public interface IGiKbGelCallFactory extends IGiKbProtGelCallFactory
{

	/**
	 *	Allocate a CacheIdx key over GelCall instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelCallByCacheIdxKey newByCacheIdxKey();

	/**
	 *	Allocate a protected CacheIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelCallByCacheIdxKey asProtected(IGiKbGelCallByCacheIdxKey src);

	/**
	 *	Allocate a public CacheIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelCallByCacheIdxKey asPublic(IGiKbGelCallByCacheIdxKey src);

	/**
	 *	Allocate a SeqIdx key over GelCall instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelCallBySeqIdxKey newBySeqIdxKey();

	/**
	 *	Allocate a protected SeqIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelCallBySeqIdxKey asProtected(IGiKbGelCallBySeqIdxKey src);

	/**
	 *	Allocate a public SeqIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelCallBySeqIdxKey asPublic(IGiKbGelCallBySeqIdxKey src);

	/**
	 *	Allocate a CallInstIdx key over GelCall instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelCallByCallInstIdxKey newByCallInstIdxKey();

	/**
	 *	Allocate a protected CallInstIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelCallByCallInstIdxKey asProtected(IGiKbGelCallByCallInstIdxKey src);

	/**
	 *	Allocate a public CallInstIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelCallByCallInstIdxKey asPublic(IGiKbGelCallByCallInstIdxKey src);

	/**
	 *	Allocate a PrevInstIdx key over GelCall instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelCallByPrevInstIdxKey newByPrevInstIdxKey();

	/**
	 *	Allocate a protected PrevInstIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelCallByPrevInstIdxKey asProtected(IGiKbGelCallByPrevInstIdxKey src);

	/**
	 *	Allocate a public PrevInstIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelCallByPrevInstIdxKey asPublic(IGiKbGelCallByPrevInstIdxKey src);

	/**
	 *	Allocate a NextInstIdx key over GelCall instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelCallByNextInstIdxKey newByNextInstIdxKey();

	/**
	 *	Allocate a protected NextInstIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelCallByNextInstIdxKey asProtected(IGiKbGelCallByNextInstIdxKey src);

	/**
	 *	Allocate a public NextInstIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelCallByNextInstIdxKey asPublic(IGiKbGelCallByNextInstIdxKey src);

	/**
	 *	Allocate a GelCall interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelCall newRec();

	/**
	 *	Allocate a protected GelCall interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelCall asProtected(IGiKbGelCall src);

	/**
	 *	Allocate a public GelCall interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelCall asPublic(IGiKbGelCall src);

	/**
	 *	Allocate a GelCall history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelCallH newHRec();

	/**
	 *	Allocate a protected GelCall history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelCallH asProtected(IGiKbGelCallH src);

	/**
	 *	Allocate a public GelCall history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelCallH asPublic(IGiKbGelCallH src);

}
