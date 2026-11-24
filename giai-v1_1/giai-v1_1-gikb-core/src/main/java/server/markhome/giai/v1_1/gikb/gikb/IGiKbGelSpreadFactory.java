
// Description: Java JPA Factory interface for GelSpread.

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
 *	IGiKbGelSpreadFactory interface for GelSpread
 */
public interface IGiKbGelSpreadFactory extends IGiKbProtGelSpreadFactory
{

	/**
	 *	Allocate a BetweenIdx key over GelSpread instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelSpreadByBetweenIdxKey newByBetweenIdxKey();

	/**
	 *	Allocate a protected BetweenIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSpreadByBetweenIdxKey asProtected(IGiKbGelSpreadByBetweenIdxKey src);

	/**
	 *	Allocate a public BetweenIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSpreadByBetweenIdxKey asPublic(IGiKbGelSpreadByBetweenIdxKey src);

	/**
	 *	Allocate a BeforeIdx key over GelSpread instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelSpreadByBeforeIdxKey newByBeforeIdxKey();

	/**
	 *	Allocate a protected BeforeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSpreadByBeforeIdxKey asProtected(IGiKbGelSpreadByBeforeIdxKey src);

	/**
	 *	Allocate a public BeforeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSpreadByBeforeIdxKey asPublic(IGiKbGelSpreadByBeforeIdxKey src);

	/**
	 *	Allocate a FirstIdx key over GelSpread instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelSpreadByFirstIdxKey newByFirstIdxKey();

	/**
	 *	Allocate a protected FirstIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSpreadByFirstIdxKey asProtected(IGiKbGelSpreadByFirstIdxKey src);

	/**
	 *	Allocate a public FirstIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSpreadByFirstIdxKey asPublic(IGiKbGelSpreadByFirstIdxKey src);

	/**
	 *	Allocate a EachIdx key over GelSpread instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelSpreadByEachIdxKey newByEachIdxKey();

	/**
	 *	Allocate a protected EachIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSpreadByEachIdxKey asProtected(IGiKbGelSpreadByEachIdxKey src);

	/**
	 *	Allocate a public EachIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSpreadByEachIdxKey asPublic(IGiKbGelSpreadByEachIdxKey src);

	/**
	 *	Allocate a LastIdx key over GelSpread instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelSpreadByLastIdxKey newByLastIdxKey();

	/**
	 *	Allocate a protected LastIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSpreadByLastIdxKey asProtected(IGiKbGelSpreadByLastIdxKey src);

	/**
	 *	Allocate a public LastIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSpreadByLastIdxKey asPublic(IGiKbGelSpreadByLastIdxKey src);

	/**
	 *	Allocate a LoneIdx key over GelSpread instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelSpreadByLoneIdxKey newByLoneIdxKey();

	/**
	 *	Allocate a protected LoneIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSpreadByLoneIdxKey asProtected(IGiKbGelSpreadByLoneIdxKey src);

	/**
	 *	Allocate a public LoneIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSpreadByLoneIdxKey asPublic(IGiKbGelSpreadByLoneIdxKey src);

	/**
	 *	Allocate a EmptyIdx key over GelSpread instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelSpreadByEmptyIdxKey newByEmptyIdxKey();

	/**
	 *	Allocate a protected EmptyIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSpreadByEmptyIdxKey asProtected(IGiKbGelSpreadByEmptyIdxKey src);

	/**
	 *	Allocate a public EmptyIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSpreadByEmptyIdxKey asPublic(IGiKbGelSpreadByEmptyIdxKey src);

	/**
	 *	Allocate a GelSpread interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelSpread newRec();

	/**
	 *	Allocate a protected GelSpread interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSpread asProtected(IGiKbGelSpread src);

	/**
	 *	Allocate a public GelSpread interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSpread asPublic(IGiKbGelSpread src);

	/**
	 *	Allocate a GelSpread history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelSpreadH newHRec();

	/**
	 *	Allocate a protected GelSpread history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelSpreadH asProtected(IGiKbGelSpreadH src);

	/**
	 *	Allocate a public GelSpread history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelSpreadH asPublic(IGiKbGelSpreadH src);

}
