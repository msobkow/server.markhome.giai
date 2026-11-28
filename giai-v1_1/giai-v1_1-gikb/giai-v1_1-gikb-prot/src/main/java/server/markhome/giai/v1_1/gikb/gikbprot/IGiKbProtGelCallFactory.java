
// Description: Java Protected Factory interface for GelCall.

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

package server.markhome.giai.v1_1.gikb.gikbprot;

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
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/*
 *	IGiKbProtGelCallFactory protected interface for GelCall
 */
public interface IGiKbProtGelCallFactory extends IGiKbPubGelCallFactory
{

	/**
	 *	Allocate a protected CacheIdx key over protected GelCall instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelCallByCacheIdxKey newProtByCacheIdxKey();

	/**
	 *	Allocate a public CacheIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelCallByCacheIdxKey asPublic(IGiKbProtGelCallByCacheIdxKey src);

	/**
	 *	Allocate a protected SeqIdx key over protected GelCall instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelCallBySeqIdxKey newProtBySeqIdxKey();

	/**
	 *	Allocate a public SeqIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelCallBySeqIdxKey asPublic(IGiKbProtGelCallBySeqIdxKey src);

	/**
	 *	Allocate a protected CallInstIdx key over protected GelCall instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelCallByCallInstIdxKey newProtByCallInstIdxKey();

	/**
	 *	Allocate a public CallInstIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelCallByCallInstIdxKey asPublic(IGiKbProtGelCallByCallInstIdxKey src);

	/**
	 *	Allocate a protected PrevInstIdx key over protected GelCall instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelCallByPrevInstIdxKey newProtByPrevInstIdxKey();

	/**
	 *	Allocate a public PrevInstIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelCallByPrevInstIdxKey asPublic(IGiKbProtGelCallByPrevInstIdxKey src);

	/**
	 *	Allocate a protected NextInstIdx key over protected GelCall instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelCallByNextInstIdxKey newProtByNextInstIdxKey();

	/**
	 *	Allocate a public NextInstIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelCallByNextInstIdxKey asPublic(IGiKbProtGelCallByNextInstIdxKey src);

	/**
	 *	Allocate a protected GelCall interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelCall newProtRec();

	/**
	 *	Allocate a public GelCall interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelCall asPublic(IGiKbProtGelCall src);

	/**
	 *	Allocate a protected GelCall history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelCallH newProtHRec();

	/**
	 *	Allocate a public GelCall history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelCallH asPublic(IGiKbProtGelCallH src);

}
