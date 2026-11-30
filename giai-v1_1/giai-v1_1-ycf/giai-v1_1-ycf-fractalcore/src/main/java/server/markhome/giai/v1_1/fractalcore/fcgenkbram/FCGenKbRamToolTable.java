/*
 *	server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation Yorkton Code Fractal 1.1.42
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI Yorkton Code Fractal 1.1.42 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
 *	pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
 *	licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.  Once this version
 *	successfully runs the knowledge base and models for the GiAI 1.1 systems, Alpha 21 will be released based on this variant of the code, and the code under
 *	The github repository git://github.com/msobkow/server.markhome.giai.giaiycf will be decommissioned and no longer included in the line and source counts for
 *	the project.
 *
 *	The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-v1_1-ycf-core Service interfaces and implementations; they are
 *	Licensed under the GNU Librery General Public License, Version 3.0 or later, or under a Commercial License purchased from Mark Stephen Sobkow by contacting
 *	him at mark.sobkow@gmai.com negotiating terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
 *	legal currency transfer facilities, and receive your customized Commercial License granting permission to extend and enhance the GNU Library GPL 3.0 or
 *	later and GNU GPL 3.0 or later licensed code base.
 *
 *	Most other GiAI code is licensed under the GNU General Public License, Version 3.0 or later, or under a Commercial License purchesed from Mark Sobkow
 *	as described above, with the sole exception of the GiAISecure and GiAIInterNet Schema Definitions and their fractal and hand-written implementations,
 *	which are Licensed under the Apache 2.0 License, as they are used to form the foundations for code used to secure end development applications and systems
 *	according to national and local security considerations, and to access the InterNet according to any security restrictions required by the duly elected
 *	government of the nation in question and the implementation of the security considerations.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application
 *	source code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or
 *	if you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian
 *	Application Source Code Development, Deployment, and Distribution.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *
 *	You may obtain a copy of the Open Source Licenses supported at:
 *
    http://gnu.org/
    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen
 *	Sobkow for a commercial license at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: Apache-2.0-or-later
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.fcgenkbram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binary.Base64;
import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKb.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;

/*
 *	CFGenKbRamToolTable in-memory RAM DbIO implementation
 *	for Tool.
 */
public class CFGenKbRamToolTable
	implements ICFGenKbToolTable
{
	private ICFGenKbSchema schema;
	private Map< CFGenKbToolPKey,
				CFGenKbToolBuff > dictByPKey
		= new HashMap< CFGenKbToolPKey,
				CFGenKbToolBuff >();
	private Map< CFGenKbToolByNameIdxKey,
			CFGenKbToolBuff > dictByNameIdx
		= new HashMap< CFGenKbToolByNameIdxKey,
			CFGenKbToolBuff >();
	private Map< CFGenKbToolByReplacesIdxKey,
				Map< CFGenKbToolPKey,
					CFGenKbToolBuff >> dictByReplacesIdx
		= new HashMap< CFGenKbToolByReplacesIdxKey,
				Map< CFGenKbToolPKey,
					CFGenKbToolBuff >>();

	public CFGenKbRamToolTable( ICFGenKbSchema argSchema ) {
		schema = argSchema;
	}

	public void createTool( CFGenKbAuthorization Authorization,
		CFGenKbToolBuff Buff )
	{
		final String S_ProcName = "createTool";
		CFGenKbToolPKey pkey = schema.getFactoryTool().newPKey();
		pkey.setRequiredId( schema.nextToolIdGen() );
		Buff.setRequiredId( pkey.getRequiredId() );
		CFGenKbToolByNameIdxKey keyNameIdx = schema.getFactoryTool().newNameIdxKey();
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		CFGenKbToolByReplacesIdxKey keyReplacesIdx = schema.getFactoryTool().newReplacesIdxKey();
		keyReplacesIdx.setOptionalReplacesId( Buff.getOptionalReplacesId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFLibPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFLibUniqueIndexViolationException( getClass(),
				S_ProcName,
				"ToolName",
				keyNameIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		Map< CFGenKbToolPKey, CFGenKbToolBuff > subdictReplacesIdx;
		if( dictByReplacesIdx.containsKey( keyReplacesIdx ) ) {
			subdictReplacesIdx = dictByReplacesIdx.get( keyReplacesIdx );
		}
		else {
			subdictReplacesIdx = new HashMap< CFGenKbToolPKey, CFGenKbToolBuff >();
			dictByReplacesIdx.put( keyReplacesIdx, subdictReplacesIdx );
		}
		subdictReplacesIdx.put( pkey, Buff );

	}

	public CFGenKbToolBuff readDerived( CFGenKbAuthorization Authorization,
		CFGenKbToolPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamTool.readDerived";
		CFGenKbToolPKey key = schema.getFactoryTool().newPKey();
		key.setRequiredId( PKey.getRequiredId() );
		CFGenKbToolBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbToolBuff lockDerived( CFGenKbAuthorization Authorization,
		CFGenKbToolPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamTool.readDerived";
		CFGenKbToolPKey key = schema.getFactoryTool().newPKey();
		key.setRequiredId( PKey.getRequiredId() );
		CFGenKbToolBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbToolBuff[] readAllDerived( CFGenKbAuthorization Authorization ) {
		final String S_ProcName = "CFGenKbRamTool.readAllDerived";
		CFGenKbToolBuff[] retList = new CFGenKbToolBuff[ dictByPKey.values().size() ];
		Iterator< CFGenKbToolBuff > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	public CFGenKbToolBuff readDerivedByNameIdx( CFGenKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "CFGenKbRamTool.readDerivedByNameIdx";
		CFGenKbToolByNameIdxKey key = schema.getFactoryTool().newNameIdxKey();
		key.setRequiredName( Name );

		CFGenKbToolBuff buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbToolBuff[] readDerivedByReplacesIdx( CFGenKbAuthorization Authorization,
		Short ReplacesId )
	{
		final String S_ProcName = "CFGenKbRamTool.readDerivedByReplacesIdx";
		CFGenKbToolByReplacesIdxKey key = schema.getFactoryTool().newReplacesIdxKey();
		key.setOptionalReplacesId( ReplacesId );

		CFGenKbToolBuff[] recArray;
		if( dictByReplacesIdx.containsKey( key ) ) {
			Map< CFGenKbToolPKey, CFGenKbToolBuff > subdictReplacesIdx
				= dictByReplacesIdx.get( key );
			recArray = new CFGenKbToolBuff[ subdictReplacesIdx.size() ];
			Iterator< CFGenKbToolBuff > iter = subdictReplacesIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFGenKbToolPKey, CFGenKbToolBuff > subdictReplacesIdx
				= new HashMap< CFGenKbToolPKey, CFGenKbToolBuff >();
			dictByReplacesIdx.put( key, subdictReplacesIdx );
			recArray = new CFGenKbToolBuff[0];
		}
		return( recArray );
	}

	public CFGenKbToolBuff readDerivedByIdIdx( CFGenKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "CFGenKbRamTool.readDerivedByIdIdx() ";
		CFGenKbToolPKey key = schema.getFactoryTool().newPKey();
		key.setRequiredId( Id );

		CFGenKbToolBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbToolBuff readBuff( CFGenKbAuthorization Authorization,
		CFGenKbToolPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamTool.readBuff";
		CFGenKbToolBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a927" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbToolBuff lockBuff( CFGenKbAuthorization Authorization,
		CFGenKbToolPKey PKey )
	{
		final String S_ProcName = "lockBuff";
		CFGenKbToolBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a927" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbToolBuff[] readAllBuff( CFGenKbAuthorization Authorization )
	{
		final String S_ProcName = "CFGenKbRamTool.readAllBuff";
		CFGenKbToolBuff buff;
		ArrayList<CFGenKbToolBuff> filteredList = new ArrayList<CFGenKbToolBuff>();
		CFGenKbToolBuff[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a927" ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new CFGenKbToolBuff[0] ) );
	}

	public CFGenKbToolBuff readBuffByIdIdx( CFGenKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "CFGenKbRamTool.readBuffByIdIdx() ";
		CFGenKbToolBuff buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && buff.getClassCode().equals( "a927" ) ) {
			return( (CFGenKbToolBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbToolBuff readBuffByNameIdx( CFGenKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "CFGenKbRamTool.readBuffByNameIdx() ";
		CFGenKbToolBuff buff = readDerivedByNameIdx( Authorization,
			Name );
		if( ( buff != null ) && buff.getClassCode().equals( "a927" ) ) {
			return( (CFGenKbToolBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbToolBuff[] readBuffByReplacesIdx( CFGenKbAuthorization Authorization,
		Short ReplacesId )
	{
		final String S_ProcName = "CFGenKbRamTool.readBuffByReplacesIdx() ";
		CFGenKbToolBuff buff;
		ArrayList<CFGenKbToolBuff> filteredList = new ArrayList<CFGenKbToolBuff>();
		CFGenKbToolBuff[] buffList = readDerivedByReplacesIdx( Authorization,
			ReplacesId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a927" ) ) {
				filteredList.add( (CFGenKbToolBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbToolBuff[0] ) );
	}

	public void updateTool( CFGenKbAuthorization Authorization,
		CFGenKbToolBuff Buff )
	{
		CFGenKbToolPKey pkey = schema.getFactoryTool().newPKey();
		pkey.setRequiredId( Buff.getRequiredId() );
		CFGenKbToolBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFLibStaleCacheDetectedException( getClass(),
				"updateTool",
				"Existing record not found",
				"Tool",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFLibCollisionDetectedException( getClass(),
				"updateTool",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		CFGenKbToolByNameIdxKey existingKeyNameIdx = schema.getFactoryTool().newNameIdxKey();
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		CFGenKbToolByNameIdxKey newKeyNameIdx = schema.getFactoryTool().newNameIdxKey();
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		CFGenKbToolByReplacesIdxKey existingKeyReplacesIdx = schema.getFactoryTool().newReplacesIdxKey();
		existingKeyReplacesIdx.setOptionalReplacesId( existing.getOptionalReplacesId() );

		CFGenKbToolByReplacesIdxKey newKeyReplacesIdx = schema.getFactoryTool().newReplacesIdxKey();
		newKeyReplacesIdx.setOptionalReplacesId( Buff.getOptionalReplacesId() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFLibUniqueIndexViolationException( getClass(),
					"updateTool",
					"ToolName",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< CFGenKbToolPKey, CFGenKbToolBuff > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		subdict = dictByReplacesIdx.get( existingKeyReplacesIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByReplacesIdx.containsKey( newKeyReplacesIdx ) ) {
			subdict = dictByReplacesIdx.get( newKeyReplacesIdx );
		}
		else {
			subdict = new HashMap< CFGenKbToolPKey, CFGenKbToolBuff >();
			dictByReplacesIdx.put( newKeyReplacesIdx, subdict );
		}
		subdict.put( pkey, Buff );

	}

	public void deleteTool( CFGenKbAuthorization Authorization,
		CFGenKbToolBuff Buff )
	{
		final String S_ProcName = "CFGenKbRamToolTable.deleteTool() ";
		String classCode;
		CFGenKbToolPKey pkey = schema.getFactoryTool().newPKey();
		pkey.setRequiredId( Buff.getRequiredId() );
		CFGenKbToolBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFLibCollisionDetectedException( getClass(),
				"deleteTool",
				pkey );
		}
		CFGenKbToolByNameIdxKey keyNameIdx = schema.getFactoryTool().newNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		CFGenKbToolByReplacesIdxKey keyReplacesIdx = schema.getFactoryTool().newReplacesIdxKey();
		keyReplacesIdx.setOptionalReplacesId( existing.getOptionalReplacesId() );

		// Validate reverse foreign keys

		if( schema.getTableToolSet().readDerivedByTool0Idx( Authorization,
					existing.getRequiredId() ).length > 0 )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteTool",
				"Lookup",
				"Tool0",
				"ToolSet",
				pkey );
		}

		// Delete is valid
		Map< CFGenKbToolPKey, CFGenKbToolBuff > subdict;

		dictByPKey.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

		subdict = dictByReplacesIdx.get( keyReplacesIdx );
		subdict.remove( pkey );

	}
	public void deleteToolByIdIdx( CFGenKbAuthorization Authorization,
		short argId )
	{
		CFGenKbToolPKey key = schema.getFactoryTool().newPKey();
		key.setRequiredId( argId );
		deleteToolByIdIdx( Authorization, key );
	}

	public void deleteToolByIdIdx( CFGenKbAuthorization Authorization,
		CFGenKbToolPKey argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		CFGenKbToolBuff cur;
		LinkedList<CFGenKbToolBuff> matchSet = new LinkedList<CFGenKbToolBuff>();
		Iterator<CFGenKbToolBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbToolBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableTool().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() );
			deleteTool( Authorization, cur );
		}
	}

	public void deleteToolByNameIdx( CFGenKbAuthorization Authorization,
		String argName )
	{
		CFGenKbToolByNameIdxKey key = schema.getFactoryTool().newNameIdxKey();
		key.setRequiredName( argName );
		deleteToolByNameIdx( Authorization, key );
	}

	public void deleteToolByNameIdx( CFGenKbAuthorization Authorization,
		CFGenKbToolByNameIdxKey argKey )
	{
		CFGenKbToolBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbToolBuff> matchSet = new LinkedList<CFGenKbToolBuff>();
		Iterator<CFGenKbToolBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbToolBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableTool().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() );
			deleteTool( Authorization, cur );
		}
	}

	public void deleteToolByReplacesIdx( CFGenKbAuthorization Authorization,
		Short argReplacesId )
	{
		CFGenKbToolByReplacesIdxKey key = schema.getFactoryTool().newReplacesIdxKey();
		key.setOptionalReplacesId( argReplacesId );
		deleteToolByReplacesIdx( Authorization, key );
	}

	public void deleteToolByReplacesIdx( CFGenKbAuthorization Authorization,
		CFGenKbToolByReplacesIdxKey argKey )
	{
		CFGenKbToolBuff cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalReplacesId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbToolBuff> matchSet = new LinkedList<CFGenKbToolBuff>();
		Iterator<CFGenKbToolBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbToolBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableTool().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() );
			deleteTool( Authorization, cur );
		}
	}

	public void releasePreparedStatements() {
	}
}fcgenkbram;
