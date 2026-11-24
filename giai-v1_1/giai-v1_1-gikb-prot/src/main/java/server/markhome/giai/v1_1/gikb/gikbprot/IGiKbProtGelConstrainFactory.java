
// Description: Java Protected Factory interface for GelConstrain.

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
 *	IGiKbProtGelConstrainFactory protected interface for GelConstrain
 */
public interface IGiKbProtGelConstrainFactory extends IGiKbPubGelConstrainFactory
{

	/**
	 *	Allocate a protected RemainderIdx key over protected GelConstrain instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelConstrainByRemainderIdxKey newProtByRemainderIdxKey();

	/**
	 *	Allocate a public RemainderIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelConstrainByRemainderIdxKey asPublic(IGiKbProtGelConstrainByRemainderIdxKey src);

	/**
	 *	Allocate a protected GelConstrain interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelConstrain newProtRec();

	/**
	 *	Allocate a public GelConstrain interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelConstrain asPublic(IGiKbProtGelConstrain src);

	/**
	 *	Allocate a protected GelConstrain history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelConstrainH newProtHRec();

	/**
	 *	Allocate a public GelConstrain history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelConstrainH asPublic(IGiKbProtGelConstrainH src);

}
