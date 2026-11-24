
// Description: Java JPA Factory interface for GelIterator.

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
 *	IGiKbGelIteratorFactory interface for GelIterator
 */
public interface IGiKbGelIteratorFactory extends IGiKbProtGelIteratorFactory
{

	/**
	 *	Allocate a BeforeIdx key over GelIterator instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelIteratorByBeforeIdxKey newByBeforeIdxKey();

	/**
	 *	Allocate a protected BeforeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIteratorByBeforeIdxKey asProtected(IGiKbGelIteratorByBeforeIdxKey src);

	/**
	 *	Allocate a public BeforeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIteratorByBeforeIdxKey asPublic(IGiKbGelIteratorByBeforeIdxKey src);

	/**
	 *	Allocate a FirstIdx key over GelIterator instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelIteratorByFirstIdxKey newByFirstIdxKey();

	/**
	 *	Allocate a protected FirstIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIteratorByFirstIdxKey asProtected(IGiKbGelIteratorByFirstIdxKey src);

	/**
	 *	Allocate a public FirstIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIteratorByFirstIdxKey asPublic(IGiKbGelIteratorByFirstIdxKey src);

	/**
	 *	Allocate a EachIdx key over GelIterator instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelIteratorByEachIdxKey newByEachIdxKey();

	/**
	 *	Allocate a protected EachIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIteratorByEachIdxKey asProtected(IGiKbGelIteratorByEachIdxKey src);

	/**
	 *	Allocate a public EachIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIteratorByEachIdxKey asPublic(IGiKbGelIteratorByEachIdxKey src);

	/**
	 *	Allocate a LastIdx key over GelIterator instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelIteratorByLastIdxKey newByLastIdxKey();

	/**
	 *	Allocate a protected LastIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIteratorByLastIdxKey asProtected(IGiKbGelIteratorByLastIdxKey src);

	/**
	 *	Allocate a public LastIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIteratorByLastIdxKey asPublic(IGiKbGelIteratorByLastIdxKey src);

	/**
	 *	Allocate a LoneIdx key over GelIterator instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelIteratorByLoneIdxKey newByLoneIdxKey();

	/**
	 *	Allocate a protected LoneIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIteratorByLoneIdxKey asProtected(IGiKbGelIteratorByLoneIdxKey src);

	/**
	 *	Allocate a public LoneIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIteratorByLoneIdxKey asPublic(IGiKbGelIteratorByLoneIdxKey src);

	/**
	 *	Allocate a EmptyIdx key over GelIterator instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelIteratorByEmptyIdxKey newByEmptyIdxKey();

	/**
	 *	Allocate a protected EmptyIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIteratorByEmptyIdxKey asProtected(IGiKbGelIteratorByEmptyIdxKey src);

	/**
	 *	Allocate a public EmptyIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIteratorByEmptyIdxKey asPublic(IGiKbGelIteratorByEmptyIdxKey src);

	/**
	 *	Allocate a GelIterator interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelIterator newRec();

	/**
	 *	Allocate a protected GelIterator interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIterator asProtected(IGiKbGelIterator src);

	/**
	 *	Allocate a public GelIterator interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIterator asPublic(IGiKbGelIterator src);

	/**
	 *	Allocate a GelIterator history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelIteratorH newHRec();

	/**
	 *	Allocate a protected GelIterator history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelIteratorH asProtected(IGiKbGelIteratorH src);

	/**
	 *	Allocate a public GelIterator history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelIteratorH asPublic(IGiKbGelIteratorH src);

}
