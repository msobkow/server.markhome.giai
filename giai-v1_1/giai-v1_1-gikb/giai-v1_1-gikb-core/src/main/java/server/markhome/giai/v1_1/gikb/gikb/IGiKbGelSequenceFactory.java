
// Description: Java JPA Factory interface for GelSequence.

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
 *	IGiKbGelSequenceFactory interface for GelSequence
 */
public interface IGiKbGelSequenceFactory extends IGiKbProtGelSequenceFactory
{

	/**
	 *	Allocate a FirstInstIdx key over GelSequence instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelSequenceByFirstInstIdxKey newByFirstInstIdxKey();

	/**
	 *	Allocate a protected FirstInstIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSequenceByFirstInstIdxKey asProtected(IGiKbGelSequenceByFirstInstIdxKey src);

	/**
	 *	Allocate a public FirstInstIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSequenceByFirstInstIdxKey asPublic(IGiKbGelSequenceByFirstInstIdxKey src);

	/**
	 *	Allocate a LastInstIdx key over GelSequence instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelSequenceByLastInstIdxKey newByLastInstIdxKey();

	/**
	 *	Allocate a protected LastInstIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSequenceByLastInstIdxKey asProtected(IGiKbGelSequenceByLastInstIdxKey src);

	/**
	 *	Allocate a public LastInstIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSequenceByLastInstIdxKey asPublic(IGiKbGelSequenceByLastInstIdxKey src);

	/**
	 *	Allocate a GelSequence interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelSequence newRec();

	/**
	 *	Allocate a protected GelSequence interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSequence asProtected(IGiKbGelSequence src);

	/**
	 *	Allocate a public GelSequence interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSequence asPublic(IGiKbGelSequence src);

	/**
	 *	Allocate a GelSequence history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelSequenceH newHRec();

	/**
	 *	Allocate a protected GelSequence history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSequenceH asProtected(IGiKbGelSequenceH src);

	/**
	 *	Allocate a public GelSequence history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSequenceH asPublic(IGiKbGelSequenceH src);

}
