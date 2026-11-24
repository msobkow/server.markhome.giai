
// Description: Java Protected Factory interface for GelIterator.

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
 *	IGiKbProtGelIteratorFactory protected interface for GelIterator
 */
public interface IGiKbProtGelIteratorFactory extends IGiKbPubGelIteratorFactory
{

	/**
	 *	Allocate a protected BeforeIdx key over protected GelIterator instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIteratorByBeforeIdxKey newProtByBeforeIdxKey();

	/**
	 *	Allocate a public BeforeIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIteratorByBeforeIdxKey asPublic(IGiKbProtGelIteratorByBeforeIdxKey src);

	/**
	 *	Allocate a protected FirstIdx key over protected GelIterator instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIteratorByFirstIdxKey newProtByFirstIdxKey();

	/**
	 *	Allocate a public FirstIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIteratorByFirstIdxKey asPublic(IGiKbProtGelIteratorByFirstIdxKey src);

	/**
	 *	Allocate a protected EachIdx key over protected GelIterator instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIteratorByEachIdxKey newProtByEachIdxKey();

	/**
	 *	Allocate a public EachIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIteratorByEachIdxKey asPublic(IGiKbProtGelIteratorByEachIdxKey src);

	/**
	 *	Allocate a protected LastIdx key over protected GelIterator instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIteratorByLastIdxKey newProtByLastIdxKey();

	/**
	 *	Allocate a public LastIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIteratorByLastIdxKey asPublic(IGiKbProtGelIteratorByLastIdxKey src);

	/**
	 *	Allocate a protected LoneIdx key over protected GelIterator instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIteratorByLoneIdxKey newProtByLoneIdxKey();

	/**
	 *	Allocate a public LoneIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIteratorByLoneIdxKey asPublic(IGiKbProtGelIteratorByLoneIdxKey src);

	/**
	 *	Allocate a protected EmptyIdx key over protected GelIterator instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIteratorByEmptyIdxKey newProtByEmptyIdxKey();

	/**
	 *	Allocate a public EmptyIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIteratorByEmptyIdxKey asPublic(IGiKbProtGelIteratorByEmptyIdxKey src);

	/**
	 *	Allocate a protected GelIterator interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIterator newProtRec();

	/**
	 *	Allocate a public GelIterator interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIterator asPublic(IGiKbProtGelIterator src);

	/**
	 *	Allocate a protected GelIterator history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIteratorH newProtHRec();

	/**
	 *	Allocate a public GelIterator history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIteratorH asPublic(IGiKbProtGelIteratorH src);

}
