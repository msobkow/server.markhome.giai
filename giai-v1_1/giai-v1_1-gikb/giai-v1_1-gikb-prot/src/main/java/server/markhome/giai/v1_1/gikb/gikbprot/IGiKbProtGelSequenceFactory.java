
// Description: Java Protected Factory interface for GelSequence.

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
 *	IGiKbProtGelSequenceFactory protected interface for GelSequence
 */
public interface IGiKbProtGelSequenceFactory extends IGiKbPubGelSequenceFactory
{

	/**
	 *	Allocate a protected FirstInstIdx key over protected GelSequence instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSequenceByFirstInstIdxKey newProtByFirstInstIdxKey();

	/**
	 *	Allocate a public FirstInstIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSequenceByFirstInstIdxKey asPublic(IGiKbProtGelSequenceByFirstInstIdxKey src);

	/**
	 *	Allocate a protected LastInstIdx key over protected GelSequence instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSequenceByLastInstIdxKey newProtByLastInstIdxKey();

	/**
	 *	Allocate a public LastInstIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSequenceByLastInstIdxKey asPublic(IGiKbProtGelSequenceByLastInstIdxKey src);

	/**
	 *	Allocate a protected GelSequence interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSequence newProtRec();

	/**
	 *	Allocate a public GelSequence interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSequence asPublic(IGiKbProtGelSequence src);

	/**
	 *	Allocate a protected GelSequence history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSequenceH newProtHRec();

	/**
	 *	Allocate a public GelSequence history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSequenceH asPublic(IGiKbProtGelSequenceH src);

}
